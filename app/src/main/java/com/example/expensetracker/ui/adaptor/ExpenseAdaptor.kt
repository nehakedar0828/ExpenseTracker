package com.example.expensetracker.ui.adaptor

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.expensetracker.R
import com.example.expensetracker.data.model.ExpenseModel
import com.example.expensetracker.databinding.ExpenseItemBinding
import java.text.NumberFormat
import java.util.Locale

class ExpenseAdaptor(private val onDeleteClick: (ExpenseModel) -> Unit): RecyclerView.Adapter<ExpenseAdaptor.ExpenseViewHolder>() {

    private var expenses = listOf<ExpenseModel>()

    fun setExpenses(newExpenses: List<ExpenseModel>) {
        expenses = newExpenses
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ExpenseViewHolder {
        val binding = ExpenseItemBinding.inflate(LayoutInflater.from(parent.context), parent,false)
        return ExpenseViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ExpenseViewHolder,
        position: Int
    ) {
        val expense = expenses[position]
        holder.binding.apply {
            tvTitle.text = expense.title
            val rupeeFormat = NumberFormat.getCurrencyInstance(Locale("en", "IN"))
            tvAmount.text = rupeeFormat.format(expense.amount)
            tvCategory.text = expense.category
            tvDate.text = expense.date

            btnDelete.setOnClickListener {
                onDeleteClick(expense)
            }
        }

        holder.itemView.setOnLongClickListener {
            onDeleteClick(expense)
            true
        }
    }

    override fun getItemCount() = expenses.size

    inner class ExpenseViewHolder(val binding: ExpenseItemBinding): RecyclerView.ViewHolder(binding.root)
}
