package com.example.expensetracker.data.repository

import androidx.lifecycle.LiveData
import com.example.expensetracker.data.local.TransactionDao
import com.example.expensetracker.data.model.TransactionEntity

class TransactionRepository(private val transactionDao: TransactionDao) {
    fun observeTransactions(): LiveData<List<TransactionEntity>> = transactionDao.observeTransactions()

    fun observeCategories(): LiveData<List<String>> = transactionDao.observeCategories()

    suspend fun insert(transaction: TransactionEntity) {
        transactionDao.insert(transaction)
    }

    suspend fun delete(transaction: TransactionEntity) {
        transactionDao.delete(transaction)
    }
}
