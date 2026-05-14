package com.example.expensetracker.ui.model

import com.example.expensetracker.data.model.TransactionType

data class FilterState(
    val transactionType: TransactionType? = null,
    val category: String? = null,
    val startDateText: String = "",
    val endDateText: String = ""
)

data class SummaryState(
    val incomeTotal: Double = 0.0,
    val expenseTotal: Double = 0.0
) {
    val balance: Double
        get() = incomeTotal - expenseTotal
}

data class MonthlySpendingEntry(
    val monthLabel: String,
    val total: Double
)
