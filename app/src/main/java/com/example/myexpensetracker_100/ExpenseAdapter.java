package com.example.myexpensetracker_100;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import java.util.List;


public class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.ExpenseViewHolder> {
    private List<Expense> expenses;
    private OnExpenseActionListener listener;
    // Interface untuk handle klik edit/delete
    public interface OnExpenseActionListener {
        void onEdit(Expense expense);
        void onDelete(Expense expense);
    }
    public ExpenseAdapter(List<Expense> expenses, OnExpenseActionListener listener) {
        this.expenses = expenses;
        this.listener = listener;
    }

    @Override
    public ExpenseViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_expense, parent, false);
        return new ExpenseViewHolder(view);
    }
    @Override
    public void onBindViewHolder(ExpenseViewHolder holder, int position) {
        Expense expense = expenses.get(position);
        holder.nameTextView.setText(expense.getName());
        holder.amountTextView.setText("Rp " + (int) expense.getAmount());
        holder.categoryTextView.setText(expense.getCategory());
        holder.dateTextView.setText(expense.getDate());
        // Handle klik edit
        holder.editButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onEdit(expense);
            }
        });

        // Handle klik delete
        holder.deleteButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDelete(expense);
            }
        });
    }
    @Override
    public int getItemCount() {
        return expenses.size();
    }

    // ViewHolder untuk efisiensi
    public static class ExpenseViewHolder extends RecyclerView.ViewHolder {
        TextView nameTextView, amountTextView, categoryTextView, dateTextView;
        Button editButton, deleteButton;
        public ExpenseViewHolder(View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(R.id.expenseName);
            amountTextView = itemView.findViewById(R.id.expenseAmount);
            categoryTextView = itemView.findViewById(R.id.expenseCategory);
            dateTextView = itemView.findViewById(R.id.expenseDate);
            editButton = itemView.findViewById(R.id.editButton);
            deleteButton = itemView.findViewById(R.id.deleteButton);
        }
    }
}
