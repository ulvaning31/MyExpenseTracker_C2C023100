package com.example.myexpensetracker_100;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import java.util.Calendar;

public class AddEditExpenseActivity extends AppCompatActivity {
    private EditText nameEditText, amountEditText;
    private Spinner categorySpinner;
    private DatePicker datePicker;
    private Button saveButton;
    private Expense expenseToEdit = null; // Null jika tambah, ada jika edit

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_expense);

        // Inisialisasi view
        nameEditText = findViewById(R.id.nameEditText);
        amountEditText = findViewById(R.id.amountEditText);
        categorySpinner = findViewById(R.id.categorySpinner);
        datePicker = findViewById(R.id.datePicker);
        saveButton = findViewById(R.id.saveButton);
        // Setup Spinner kategori
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.categories, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        categorySpinner.setAdapter(adapter);
        // Cek jika mode edit (Intent memiliki extra "expense")
        Intent intent = getIntent();
        if (intent.hasExtra("expense")) {
            expenseToEdit = (Expense) intent.getSerializableExtra("expense");
            preFillData(expenseToEdit);
        }
        // Handle klik tombol simpan
        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveExpense();
            }
        });
    }

    private void preFillData(Expense expense) {
        nameEditText.setText(expense.getName());
        amountEditText.setText(String.valueOf(expense.getAmount()));
        // Set kategori di Spinner
        String[] categories = getResources().getStringArray(R.array.categories);
        for (int i = 0; i < categories.length; i++) {
            if (categories[i].equals(expense.getCategory())) {
                categorySpinner.setSelection(i);
                break;
            }
        }
        // Set tanggal di DatePicker (parse dari string dd/MM/yyyy)
        String[] dateParts = expense.getDate().split("/");
        int day = Integer.parseInt(dateParts[0]);
        int month = Integer.parseInt(dateParts[1]) - 1; // Month dimulai dari 0
        int year = Integer.parseInt(dateParts[2]);
        datePicker.updateDate(year, month, day);
    }

    private void saveExpense() {
        String name = nameEditText.getText().toString().trim();
        String amountStr = amountEditText.getText().toString().trim();
        String category = categorySpinner.getSelectedItem().toString();
        int day = datePicker.getDayOfMonth();
        int month = datePicker.getMonth() + 1; // Month dimulai dari 0
        int year = datePicker.getYear();
        String date = String.format("%02d/%02d/%04d", day, month, year);
        // Validasi input
        if (name.isEmpty() || amountStr.isEmpty() || category.isEmpty()) {
            Toast.makeText(this, "Semua field harus diisi!", Toast.LENGTH_SHORT).show();
            return;
        }
        double amount;
        try {
            amount = Double.parseDouble(amountStr);
            if (amount <= 0) {
                Toast.makeText(this, "Nominal harus lebih dari 0!", Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Nominal harus berupa angka!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Buat atau update Expense
        Expense expense;
        if (expenseToEdit != null) {
            expense = expenseToEdit;
            expense.setName(name);
            expense.setAmount(amount);
            expense.setCategory(category);
            expense.setDate(date);
        } else {
            expense = new Expense(name, amount, category, date);
        }
        // Kembali ke MainActivity dengan data
        Intent resultIntent = new Intent();
        resultIntent.putExtra("expense", expense);
        setResult(RESULT_OK, resultIntent);
        finish();
    }
}
