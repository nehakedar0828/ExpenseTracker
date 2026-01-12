package com.example.expensetracker.ui.view

import android.os.Bundle
import android.util.Log
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.expensetracker.R
import com.example.expensetracker.data.model.ExpenseModel
import com.example.expensetracker.databinding.ActivityMainBinding
import com.example.expensetracker.databinding.DialogAddExpenseBinding
import com.example.expensetracker.ui.adaptor.ExpenseAdaptor
import com.example.expensetracker.ui.viewModel.ExpenseViewModel
import com.google.android.material.floatingactionbutton.FloatingActionButton
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var expenseViewModel: ExpenseViewModel
    private lateinit var expenseAdaptor: ExpenseAdaptor


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        expenseAdaptor = ExpenseAdaptor{ expense ->
            expenseViewModel.delete(expense)
        }

        binding.recyclerView.adapter = expenseAdaptor
        binding.recyclerView.layoutManager = LinearLayoutManager(this)

            expenseViewModel = ViewModelProvider(
                this,
                ViewModelProvider.AndroidViewModelFactory.getInstance(application)
            )[ExpenseViewModel::class.java]

            expenseViewModel.allExpenses.observe(this) { list->
                Log.d("ExpenseList","Expense in DB: $list")
                expenseAdaptor.setExpenses(list)
            }

        expenseViewModel.totalAmount.observe(this) { total ->
            val rupeeFormat = NumberFormat.getCurrencyInstance(Locale("en", "IN"))
            binding.tvTotal.text = "Total: ${rupeeFormat.format(total ?: 0.0)}"
        }

            binding.fabAdd.setOnClickListener {
                showAddDialog()
            }

        binding.btnReset.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Reset All Expenses")
                .setMessage("Are you sure you want to reset all expenses?")
                .setPositiveButton("Yes") { _, _ ->
                    expenseViewModel.resetAllExpenses()
                }
                .setNegativeButton("Cancel", null)
                .show()
        }
        }

    private fun showAddDialog() {
        val dialogBinding = DialogAddExpenseBinding.inflate(layoutInflater)
        val dialog = AlertDialog.Builder(this)
            .setTitle(R.string.add_expense)
            .setView(dialogBinding.root)
            .setPositiveButton("Add"){
                    _, _ ->
                val title = dialogBinding.etTitle.text.toString()
                val amount = dialogBinding.etAmount.text.toString().toDoubleOrNull() ?: 0.0
                val category = dialogBinding.etCategory.text.toString()
                val date = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(Date())
                val expense =
                    ExpenseModel(title = title, amount = amount, category = category, date = date)

                expenseViewModel.insert(expense)
            }
            .setNegativeButton("Cancel", null)
            .create()

        dialog.show()
    }

}

