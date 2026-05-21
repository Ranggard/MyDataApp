package com.example.mydataapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private Button btnLogin, btnCancel;
    
    // Nama file SharedPreferences untuk menyimpan sesi login
    private static final String PREF_NAME = "UserPrefs";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";
    private static final String KEY_USERNAME = "username";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Inisialisasi komponen UI
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnCancel = findViewById(R.id.btnCancel);

        // Aksi ketika tombol Login diklik
        btnLogin.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            // Validasi data kosong
            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(LoginActivity.this, "Error: Username dan password tidak boleh kosong!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Validasi Kredensial (Hardcode: admin & admin123)
            if (username.equals("admin") && password.equals("admin123")) {
                
                // Simpan status isLoggedIn dan username ke SharedPreferences
                SharedPreferences sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putBoolean(KEY_IS_LOGGED_IN, true);
                editor.putString(KEY_USERNAME, username);
                editor.apply();

                Toast.makeText(LoginActivity.this, "Login Berhasil!", Toast.LENGTH_SHORT).show();

                // Pindah ke DashboardActivity (Halaman 2)
                Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
                startActivity(intent);
                finish();
                
            } else {
                // Kredensial Salah
                Toast.makeText(LoginActivity.this, "Error: Username atau Password Salah!", Toast.LENGTH_SHORT).show();
            }
        });

        // Aksi ketika tombol Cancel diklik
        btnCancel.setOnClickListener(v -> {
            // Mengosongkan isian EditText
            etUsername.setText("");
            etPassword.setText("");
            Toast.makeText(LoginActivity.this, "Input dibersihkan!", Toast.LENGTH_SHORT).show();
        });
    }
}
