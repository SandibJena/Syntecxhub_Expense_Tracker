package com.example.expensetracker.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MediatorLiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expensetracker.data.model.TransactionEntity
import com.example.expensetracker.data.model.TransactionType
import com.example.expensetracker.data.repository.TransactionRepository
import com.example.expensetracker.ui.model.FilterState
import com.example.expensetracker.ui.model.MonthlySpendingEntry
import com.example.expensetracker.ui.model.SummaryState
import com.example.expensetracker.util.DateUtils
import kotlinx.coroutines.launch
import java.util.LinkedHashMap

class TransactionViewModel(
    private val repository: TransactionRepository
) : ViewModel() {

    val transactions: LiveData<List<TransactionEntity>> = repository.observeTransactions()

    val categories: LiveData<List<String>> = MediatorLiveData<List<String>>().apply {
        addSource(repository.observeCategories()) { values ->
            val filtered = values.filter { it.isNotBlank() }
            value = filtered.sortedBy { it.lowercase() }
        }
    }

    private val filterState = MutableLiveData(FilterState())

    val filteredTransactions: LiveData<List<TransactionEntity>> = MediatorLiveData<List<TransactionEntity>>().apply {
        fun recompute() {
            val currentTransactions = transactions.value.orEmpty()
            value = applyFilters(currentTransactions, filterState.value ?: FilterState())
        }

        addSource(transactions) { recompute() }
        addSource(filterState) { recompute() }
    }

    val summaryState: LiveData<SummaryState> = MediatorLiveData<SummaryState>().apply {
        addSource(filteredTransactions) { transactions ->
            value = buildSummary(transactions)
        }
    }

    val monthlySpending: LiveData<List<MonthlySpendingEntry>> = MediatorLiveData<List<MonthlySpendingEntry>>().apply {
        addSource(filteredTransactions) { transactions ->
            value = buildMonthlySpending(transactions)
        }
    }

    fun updateFilters(state: FilterState) {
        filterState.value = state
    }

    fun resetFilters() {
        filterState.value = FilterState()
    }

    fun addTransaction(
        title: String,
        amount: Double,
        category: String,
        note: String,
        dateMillis: Long,
        transactionType: TransactionType
    ) {
        viewModelScope.launch {
            repository.insert(
                TransactionEntity(
                    title = title,
                    amount = amount,
                    category = category,
                    type = transactionType.name,
                    dateMillis = dateMillis,
                    note = note.ifBlank { null }
                )
            )
        }
    }

    fun deleteTransaction(transaction: TransactionEntity) {
        viewModelScope.launch {
            repository.delete(transaction)
        }
    }

    fun currentFilterState(): FilterState = filterState.value ?: FilterState()

    private fun applyFilters(
        source: List<TransactionEntity>,
        filterState: FilterState
    ): List<TransactionEntity> {
        val startMillis = DateUtils.parseDate(filterState.startDateText)?.let { DateUtils.startOfDay(it) }
        val endMillis = DateUtils.parseDate(filterState.endDateText)?.let { DateUtils.endOfDay(it) }

        return source.filter { transaction ->
            val matchesType = filterState.transactionType == null || transaction.type == filterState.transactionType.name
            val matchesCategory = filterState.category.isNullOrBlank() || transaction.category.equals(filterState.category, ignoreCase = true)
            val matchesStart = startMillis == null || transaction.dateMillis >= startMillis
            val matchesEnd = endMillis == null || transaction.dateMillis <= endMillis
            matchesType && matchesCategory && matchesStart && matchesEnd
        }
    }

    private fun buildSummary(transactions: List<TransactionEntity>): SummaryState {
        var income = 0.0
        var expense = 0.0
        transactions.forEach { transaction ->
            when (TransactionType.valueOf(transaction.type)) {
                TransactionType.INCOME -> income += transaction.amount
                TransactionType.EXPENSE -> expense += transaction.amount
            }
        }
        return SummaryState(incomeTotal = income, expenseTotal = expense)
    }

    private fun buildMonthlySpending(transactions: List<TransactionEntity>): List<MonthlySpendingEntry> {
        val groupedByMonth = LinkedHashMap<String, Double>()
        transactions
            .filter { it.type == TransactionType.EXPENSE.name }
            .sortedBy { it.dateMillis }
            .forEach { transaction ->
                val monthKey = DateUtils.monthKey(transaction.dateMillis)
                groupedByMonth[monthKey] = (groupedByMonth[monthKey] ?: 0.0) + transaction.amount
            }

        return groupedByMonth.entries.map { (monthKey, total) ->
            val parsedLabel = DateUtils.parseDate("$monthKey-01")?.let { DateUtils.formatMonthLabel(it) }
            MonthlySpendingEntry(monthLabel = parsedLabel ?: monthKey, total = total)
        }
    }
}
