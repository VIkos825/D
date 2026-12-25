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

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        DatabaseHelper db = new DatabaseHelper(this);
        EditText etLogin = findViewById(R.id.etLogin);
        EditText etPass = findViewById(R.id.etPass);

        findViewById(R.id.btnLogin).setOnClickListener(v -> {
            int Id = db.Login(etLogin.getText().toString(), etPass.getText().toString());
            if(Id != -1)
            {
                Intent i = new Intent(this, MainActivity.class);
                i.putExtra("ID", Id);
                startActivity(i);
            }
            else Toast.makeText(this, "Ошибка входа!", Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btnReg).setOnClickListener(v ->
            startActivity(new Intent(this, RegisterActivity.class)));
    }


}