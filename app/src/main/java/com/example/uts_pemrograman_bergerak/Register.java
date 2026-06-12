package com.example.uts_pemrograman_bergerak;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class Register extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private Button btnRegister;
    private TextView tvToLogin;
    private Database dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnRegister = findViewById(R.id.btnRegister);
        tvToLogin = findViewById(R.id.tvToLogin);

        dbHelper = new Database(this);

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = etUsername.getText().toString().trim();
                String password = etPassword.getText().toString().trim();

                if (username.isEmpty() || password.isEmpty()) {
                    Toast.makeText(Register.this, "Harap isi semua field!", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Simpan ke SQLite
                boolean isSuccess = dbHelper.insertUser(username, password);

                if (isSuccess) {
                    Toast.makeText(Register.this, "Registrasi Berhasil! Silakan Login", Toast.LENGTH_LONG).show();
                    Intent login_acdress = new Intent(Register.this, MainActivity.class);
                    startActivity(login_acdress);
                    finish();
                } else {
                    Toast.makeText(Register.this, "Registrasi Gagal!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        tvToLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent login_acdress = new Intent(Register.this, MainActivity.class);
                startActivity(login_acdress);
                finish();
            }
        });
    }
}