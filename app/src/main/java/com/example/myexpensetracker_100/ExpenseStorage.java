package com.example.myexpensetracker_100;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class ExpenseStorage {
    private SharedPreferences prefs;
    private Gson gson;
    private static final String KEY_EXPENSES = "expense_list";

    public ExpenseStorage(Context context) {
        prefs = context.getSharedPreferences("expenses", Context.MODE_PRIVATE);
        gson = new Gson();
    }

    public void saveExpenses(List<Expense> expenses) {
        String json = gson.toJson(expenses);
        prefs.edit().putString(KEY_EXPENSES, json).apply();
    }

    public List<Expense> loadExpenses() {
        String json = prefs.getString(KEY_EXPENSES, null);
        if (json != null) {
            Type type = new TypeToken<List<Expense>>() {}.getType();
            return gson.fromJson(json, type);
        } else {
            return new ArrayList<>();
        }
    }
}
