package com.example.expensetracker.ui

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.room.Room
import com.example.expensetracker.R
import com.example.expensetracker.data.local.AppDatabase
import com.example.expensetracker.data.model.TransactionType
import com.example.expensetracker.data.repository.TransactionRepository
import com.example.expensetracker.ui.model.FilterState
import com.example.expensetracker.ui.model.MonthlySpendingEntry
import com.example.expensetracker.util.CsvExporter
import com.example.expensetracker.util.DateUtils
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import com.github.mikephil.charting.utils.ColorTemplate
import com.google.android.material.datepicker.MaterialDatePicker
import java.io.OutputStreamWriter
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: TransactionViewModel
    private lateinit var transactionAdapter: TransactionAdapter

    private lateinit var summaryIncomeValue: TextView
    private lateinit var summaryExpenseValue: TextView
    private lateinit var summaryBalanceValue: TextView
    private lateinit var categoryFilterSpinner: Spinner
    private lateinit var typeFilterSpinner: Spinner
    private lateinit var startDateFilterInput: EditText
    private lateinit var endDateFilterInput: EditText
    private lateinit var titleInput: EditText
    private lateinit var amountInput: EditText
    private lateinit var categoryInput: EditText
    private lateinit var noteInput: EditText
    private lateinit var dateInput: EditText
    private lateinit var emptyStateText: TextView
    private lateinit var monthlyChart: com.github.mikephil.charting.charts.BarChart

    private val currencyFormat = NumberFormat.getCurrencyInstance(Locale.getDefault())
    private val exportLauncher = registerForActivityResult(ActivityResultContracts.CreateDocument("text/csv")) { uri ->
        if (uri != null) {
            exportTransactions(uri)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "expense_tracker.db"
        ).build()
        val repository = TransactionRepository(database.transactionDao())
        viewModel = ViewModelProvider(this, TransactionViewModelFactory(repository))[TransactionViewModel::class.java]

        bindViews()
        setupRecyclerView()
        setupSpinners()
        setupDateFields()
        setupActions()
        observeViewModel()

        dateInput.setText(DateUtils.formatDate(DateUtils.today()))
    }

    private fun bindViews() {
        summaryIncomeValue = findViewById(R.id.summaryIncomeValue)
        summaryExpenseValue = findViewById(R.id.summaryExpenseValue)
        summaryBalanceValue = findViewById(R.id.summaryBalanceValue)
        categoryFilterSpinner = findViewById(R.id.categoryFilterSpinner)
        typeFilterSpinner = findViewById(R.id.transactionTypeFilterSpinner)
        startDateFilterInput = findViewById(R.id.startDateFilterInput)
        endDateFilterInput = findViewById(R.id.endDateFilterInput)
        titleInput = findViewById(R.id.titleInput)
        amountInput = findViewById(R.id.amountInput)
        categoryInput = findViewById(R.id.categoryInput)
        noteInput = findViewById(R.id.noteInput)
        dateInput = findViewById(R.id.dateInput)
        emptyStateText = findViewById(R.id.emptyStateText)
        monthlyChart = findViewById(R.id.monthlyChart)
    }

    private fun setupRecyclerView() {
        transactionAdapter = TransactionAdapter { transaction ->
            viewModel.deleteTransaction(transaction)
        }
        findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.transactionsRecyclerView).apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = transactionAdapter
            isNestedScrollingEnabled = false
        }
    }

    private fun setupSpinners() {
        val typeOptions = listOf(
            getString(R.string.all_types),
            getString(R.string.income),
            getString(R.string.expense)
        )
        typeFilterSpinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, typeOptions)

        val categoryOptions = mutableListOf(getString(R.string.all_categories))
        categoryFilterSpinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, categoryOptions)
    }

    private fun setupDateFields() {
        startDateFilterInput.setOnClickListener { showDatePicker(startDateFilterInput) }
        endDateFilterInput.setOnClickListener { showDatePicker(endDateFilterInput) }
        dateInput.setOnClickListener { showDatePicker(dateInput) }
    }

    private fun setupActions() {
        findViewById<View>(R.id.applyFiltersButton).setOnClickListener {
            applyFilters()
        }
        findViewById<View>(R.id.resetFiltersButton).setOnClickListener {
            resetFilters()
        }
        findViewById<View>(R.id.addTransactionButton).setOnClickListener {
            addTransaction()
        }
        findViewById<View>(R.id.exportCsvButton).setOnClickListener {
            exportLauncher.launch("expense_tracker_export.csv")
        }
    }

    private fun observeViewModel() {
        viewModel.summaryState.observe(this) { summary ->
            summaryIncomeValue.text = currencyFormat.format(summary.incomeTotal)
            summaryExpenseValue.text = currencyFormat.format(summary.expenseTotal)
            summaryBalanceValue.text = currencyFormat.format(summary.balance)
            summaryBalanceValue.setTextColor(
                ContextCompat.getColor(
                    this,
                    if (summary.balance >= 0) R.color.income_green else R.color.expense_red
                )
            )
        }

        viewModel.filteredTransactions.observe(this) { transactions ->
            transactionAdapter.submitList(transactions)
            emptyStateText.visibility = if (transactions.isEmpty()) View.VISIBLE else View.GONE
        }

        viewModel.monthlySpending.observe(this) { entries ->
            updateChart(entries)
        }

        viewModel.categories.observe(this) { categories ->
            val spinnerItems = mutableListOf(getString(R.string.all_categories))
            spinnerItems.addAll(categories)
            val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, spinnerItems)
            categoryFilterSpinner.adapter = adapter
        }
    }

    private fun applyFilters() {
        val selectedType = when (typeFilterSpinner.selectedItemPosition) {
            1 -> TransactionType.INCOME
            2 -> TransactionType.EXPENSE
            else -> null
        }
        val selectedCategory = categoryFilterSpinner.selectedItem?.toString()?.takeIf {
            it.isNotBlank() && it != getString(R.string.all_categories)
        }
        viewModel.updateFilters(
            FilterState(
                transactionType = selectedType,
                category = selectedCategory,
                startDateText = startDateFilterInput.text?.toString().orEmpty(),
                endDateText = endDateFilterInput.text?.toString().orEmpty()
            )
        )
    }

    private fun resetFilters() {
        typeFilterSpinner.setSelection(0)
        categoryFilterSpinner.setSelection(0)
        startDateFilterInput.text?.clear()
        endDateFilterInput.text?.clear()
        viewModel.resetFilters()
    }

    private fun addTransaction() {
        val title = titleInput.text?.toString().orEmpty().trim()
        val amountText = amountInput.text?.toString().orEmpty().trim()
        val category = categoryInput.text?.toString().orEmpty().trim()
        val note = noteInput.text?.toString().orEmpty().trim()
        val dateText = dateInput.text?.toString().orEmpty().trim()

        if (title.isBlank()) {
            toast("Enter a title")
            return
        }
        val amount = amountText.toDoubleOrNull()
        if (amount == null || amount <= 0.0) {
            toast("Enter a valid amount")
            return
        }
        if (category.isBlank()) {
            toast("Enter a category")
            return
        }

        val parsedDate = DateUtils.parseDate(dateText) ?: DateUtils.today()
        val selectedType = if (findViewById<android.widget.RadioButton>(R.id.incomeRadioButton).isChecked) {
            TransactionType.INCOME
        } else {
            TransactionType.EXPENSE
        }

        viewModel.addTransaction(
            title = title,
            amount = amount,
            category = category,
            note = note,
            dateMillis = parsedDate,
            transactionType = selectedType
        )

        titleInput.text?.clear()
        amountInput.text?.clear()
        categoryInput.text?.clear()
        noteInput.text?.clear()
        dateInput.setText(DateUtils.formatDate(DateUtils.today()))
        toast("Saved")
    }

    private fun showDatePicker(targetField: EditText) {
        val initialSelection = DateUtils.parseDate(targetField.text?.toString().orEmpty()) ?: System.currentTimeMillis()
        val picker = MaterialDatePicker.Builder.datePicker()
            .setTitleText("Select date")
            .setSelection(initialSelection)
            .build()

        picker.addOnPositiveButtonClickListener { selectedMillis ->
            targetField.setText(DateUtils.formatDate(selectedMillis))
        }
        picker.show(supportFragmentManager, "date_picker_${targetField.id}")
    }

    private fun exportTransactions(uri: android.net.Uri) {
        val transactions = viewModel.filteredTransactions.value.orEmpty()
        val csv = CsvExporter.buildCsv(transactions)
        contentResolver.openOutputStream(uri)?.use { outputStream ->
            OutputStreamWriter(outputStream, Charsets.UTF_8).use { writer ->
                writer.write(csv)
                writer.flush()
            }
            toast("CSV exported")
        } ?: toast("Unable to export file")
    }

    private fun updateChart(entries: List<MonthlySpendingEntry>) {
        if (entries.isEmpty()) {
            monthlyChart.clear()
            monthlyChart.setNoDataText("No expense data for the selected filters")
            monthlyChart.invalidate()
            return
        }

        val barEntries = entries.mapIndexed { index, entry ->
            BarEntry(index.toFloat(), entry.total.toFloat())
        }
        val dataSet = BarDataSet(barEntries, getString(R.string.chart_title)).apply {
            color = ContextCompat.getColor(this@MainActivity, R.color.chart_primary)
            valueTextColor = ContextCompat.getColor(this@MainActivity, R.color.on_surface)
            setDrawValues(true)
        }
        monthlyChart.data = BarData(dataSet).apply {
            barWidth = 0.65f
        }
        monthlyChart.description.isEnabled = false
        monthlyChart.legend.isEnabled = false
        monthlyChart.axisRight.isEnabled = false
        monthlyChart.axisLeft.axisMinimum = 0f
        monthlyChart.setFitBars(true)
        monthlyChart.xAxis.apply {
            position = XAxis.XAxisPosition.BOTTOM
            granularity = 1f
            setDrawGridLines(false)
            valueFormatter = IndexAxisValueFormatter(entries.map { it.monthLabel })
        }
        monthlyChart.animateY(600)
        monthlyChart.invalidate()
    }

    private fun toast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
