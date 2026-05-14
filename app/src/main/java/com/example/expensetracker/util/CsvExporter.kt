package com.example.expensetracker.util

import com.example.expensetracker.data.model.TransactionEntity
import java.text.NumberFormat
import java.util.Locale

object CsvExporter {
    fun buildCsv(transactions: List<TransactionEntity>): String {
        val currencyFormat = NumberFormat.getNumberInstance(Locale.US)
        val builder = StringBuilder()
        builder.appendLine("id,title,amount,category,type,date,note")
        transactions.forEach { transaction ->
            builder.append(transaction.id).append(',')
                .append(escape(transaction.title)).append(',')
                .append(currencyFormat.format(transaction.amount)).append(',')
                .append(escape(transaction.category)).append(',')
                .append(escape(transaction.type)).append(',')
                .append(escape(DateUtils.formatDate(transaction.dateMillis))).append(',')
                .append(escape(transaction.note.orEmpty()))
                .appendLine()
        }
        return builder.toString()
    }

    private fun escape(value: String): String =
        "\"${value.replace("\"", "\"\"")}\""
}
