package com.example.myexpensetracker_100;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private ExpenseStorage expenseStorage;
    private ExpenseAdapter expenseAdapter;
    private List<Expense> expenses;
    private static final int ADD_REQUEST_CODE = 1;
    private static final int EDIT_REQUEST_CODE = 2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        expenseStorage = new ExpenseStorage(this);
        expenses = expenseStorage.loadExpenses();
        expenseAdapter = new ExpenseAdapter(expenses, new ExpenseAdapter.OnExpenseActionListener() {
            @Override
            public void onEdit(Expense expense) {
                editExpense(expense);
            }

            @Override
            public void onDelete(Expense expense) {
                deleteExpense(expense);

            }
        });

        RecyclerView recyclerView = findViewById(R.id.expenseRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(expenseAdapter);
        FloatingActionButton fab = findViewById(R.id.addExpenseFab);
        fab.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddEditExpenseActivity.class);
            startActivityForResult(intent, ADD_REQUEST_CODE);
        });
        updateTotal();
    }
    private void updateTotal() {
        double total = 0;
        for (Expense e : expenses) {
            total += e.getAmount();
        }
        TextView totalText = findViewById(R.id.totalExpenseText);
        totalText.setText("Total Pengeluaran: Rp " + (int) total);
    }

    private void editExpense(Expense expense) {
        Intent intent = new Intent(MainActivity.this, AddEditExpenseActivity.class);
        intent.putExtra("expense", expense); // Kirim data expense untuk edit
        startActivityForResult(intent, EDIT_REQUEST_CODE);
    }
    private void deleteExpense(Expense expense) {
        expenses.remove(expense);
        expenseStorage.saveExpenses(expenses);
        expenseAdapter.notifyDataSetChanged();
        updateTotal();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK && data != null) {
            Expense expense = (Expense) data.getSerializableExtra("expense");
            if (requestCode == ADD_REQUEST_CODE) {
                expenses.add(expense);
            } else if (requestCode == EDIT_REQUEST_CODE) {
                // Update expense yang ada (cari berdasarkan id)
                for (int i = 0; i < expenses.size(); i++) {
                    if (expenses.get(i).getId().equals(expense.getId())) {
                        expenses.set(i, expense);
                        break;
                    }
                }
            }
            expenseStorage.saveExpenses(expenses);
            expenseAdapter.notifyDataSetChanged();
            updateTotal();
        }
    }
}
