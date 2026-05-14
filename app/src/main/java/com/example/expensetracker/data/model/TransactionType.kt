package com.example.expensetracker.data.model

enum class TransactionType(val label: String) {
    INCOME("Income"),
    EXPENSE("Expense");

    override fun toString(): String = label
}
