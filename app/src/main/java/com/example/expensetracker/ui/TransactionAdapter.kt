package com.example.expensetracker.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.expensetracker.R
import com.example.expensetracker.data.model.TransactionEntity
import com.example.expensetracker.data.model.TransactionType
import com.example.expensetracker.util.DateUtils
import com.google.android.material.button.MaterialButton
import java.text.NumberFormat
import java.util.Locale

class TransactionAdapter(
    private val onDeleteClick: (TransactionEntity) -> Unit
) : ListAdapter<TransactionEntity, TransactionAdapter.TransactionViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TransactionViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_transaction, parent, false)
        return TransactionViewHolder(view)
    }

    override fun onBindViewHolder(holder: TransactionViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class TransactionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val titleText: TextView = itemView.findViewById(R.id.itemTitleText)
        private val metaText: TextView = itemView.findViewById(R.id.itemMetaText)
        private val noteText: TextView = itemView.findViewById(R.id.itemNoteText)
        private val amountText: TextView = itemView.findViewById(R.id.itemAmountText)
        private val deleteButton: MaterialButton = itemView.findViewById(R.id.deleteButton)
        private val currencyFormat = NumberFormat.getCurrencyInstance(Locale.getDefault())

        fun bind(transaction: TransactionEntity) {
            val type = TransactionType.valueOf(transaction.type)
            titleText.text = transaction.title
            metaText.text = buildString {
                append(DateUtils.formatDate(transaction.dateMillis))
                append(" • ")
                append(transaction.category)
                append(" • ")
                append(type.label)
            }
            noteText.text = transaction.note?.takeIf { it.isNotBlank() } ?: itemView.context.getString(R.string.no_transactions)
            noteText.visibility = if (transaction.note.isNullOrBlank()) View.GONE else View.VISIBLE

            val amountPrefix = if (type == TransactionType.INCOME) "+" else "-"
            amountText.text = amountPrefix + currencyFormat.format(transaction.amount)
            amountText.setTextColor(
                ContextCompat.getColor(
                    itemView.context,
                    if (type == TransactionType.INCOME) R.color.income_green else R.color.expense_red
                )
            )

            deleteButton.setOnClickListener { onDeleteClick(transaction) }
        }
    }

    private object DiffCallback : DiffUtil.ItemCallback<TransactionEntity>() {
        override fun areItemsTheSame(oldItem: TransactionEntity, newItem: TransactionEntity): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: TransactionEntity, newItem: TransactionEntity): Boolean =
            oldItem == newItem
    }
}
