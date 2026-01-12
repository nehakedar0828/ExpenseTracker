package com.example.expensetracker.repository

import androidx.lifecycle.LiveData
import com.example.expensetracker.data.dao.ExpenseDao
import com.example.expensetracker.data.model.ExpenseModel

class ExpenseRepository(private val expenseDao: ExpenseDao) {

    val allExpenses: LiveData<List<ExpenseModel>> = expenseDao.getAllExpenses()
    val totalAmount: LiveData<Double> = expenseDao.getTotalAmount()

    suspend fun insert(expense: ExpenseModel) {
        expenseDao.insert(expense)
    }

    suspend fun delete(expense: ExpenseModel) {
        expenseDao.delete(expense)
    }

    suspend fun deleteAll(){
        expenseDao.deleteAllExpenses()
    }

}