package com.example.myapplication3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        DatabaseHelper db = new DatabaseHelper(this);
        EditText etTitle = findViewById(R.id.etTitle);
        EditText etSum = findViewById(R.id.etSum);
        ListView listView = findViewById(R.id.listView);
        int userId = getIntent().getIntExtra("ID", -1);


        listView.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, db.GetExpenses(userId)));
        findViewById(R.id.btnAdd).setOnClickListener(v -> {
            if (!etSum.getText().toString().isEmpty() | !etTitle.getText().toString().isEmpty()) {
                db.AddExpense(userId, etTitle.getText().toString(), etSum.getText().toString());
                etTitle.setText("");
                etSum.setText("");
                listView.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, db.GetExpenses(userId)));
            } else Toast.makeText(this, "Название или сумма не должны быть пустыми", Toast.LENGTH_SHORT).show();

        });

    }
}