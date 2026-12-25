package com.example.myapplication3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        DatabaseHelper db = new DatabaseHelper(this);
        EditText etLogin = findViewById(R.id.etLogin);
        EditText etPass = findViewById(R.id.etPass);

        findViewById(R.id.btnReg).setOnClickListener(v -> {
            if(db.Register(etLogin.getText().toString(), etPass.getText().toString()))
            {
                Toast.makeText(this, "Готово", Toast.LENGTH_SHORT).show();
                finish();
            }
            else Toast.makeText(this, "Логин занят!", Toast.LENGTH_SHORT).show();

        });


    }
}