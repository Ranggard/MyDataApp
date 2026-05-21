package com.example.mydataapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class DashboardActivity extends AppCompatActivity {

    private TextView tvWelcome;
    private Button btnLogout, btnTambah;
    private EditText etNim, etNama, etProdi, etKelas, etAlamat, etEmail;
    
    private ListView listViewData;
    private ArrayList<Student> studentList;
    private StudentAdapter adapter;

    private static final String PREF_NAME = "UserPrefs";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";
    private static final String KEY_USERNAME = "username";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // 1. Inisialisasi Komponen UI
        tvWelcome = findViewById(R.id.tvWelcome);
        btnLogout = findViewById(R.id.btnLogout);
        btnTambah = findViewById(R.id.btnTambah);
        
        etNim = findViewById(R.id.etNim);
        etNama = findViewById(R.id.etNama);
        etProdi = findViewById(R.id.etProgramStudi);
        etKelas = findViewById(R.id.etKelas);
        etAlamat = findViewById(R.id.etAlamat);
        etEmail = findViewById(R.id.etEmail);
        
        listViewData = findViewById(R.id.listViewData);

        // 2. Mengambil Sesi Pengguna dari SharedPreferences & Menampilkan Ucapan Selamat Datang
        SharedPreferences sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        String username = sharedPreferences.getString(KEY_USERNAME, "Pengguna");
        tvWelcome.setText("Selamat Datang, " + username + "!");

        // 3. Konfigurasi List & Adapter Kustom
        studentList = new ArrayList<>();
        adapter = new StudentAdapter(this, studentList);
        listViewData.setAdapter(adapter);

        // 4. Aksi Tombol "Tambah Data"
        btnTambah.setOnClickListener(v -> {
            // Ambil semua string input
            String nim = etNim.getText().toString().trim();
            String nama = etNama.getText().toString().trim();
            String prodi = etProdi.getText().toString().trim();
            String kelas = etKelas.getText().toString().trim();
            String alamat = etAlamat.getText().toString().trim();
            String email = etEmail.getText().toString().trim();

            // Validasi Input: Pastikan tidak ada data yang kosong
            if (nim.isEmpty() || nama.isEmpty() || prodi.isEmpty() || 
                kelas.isEmpty() || alamat.isEmpty() || email.isEmpty()) {
                
                Toast.makeText(DashboardActivity.this, "Gagal: Harap isi semua form input!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Buat objek Student baru
            Student newStudent = new Student(nim, nama, prodi, kelas, alamat, email);
            
            // Tambahkan objek tersebut ke list
            studentList.add(newStudent);
            
            // Beritahu adapter bahwa data telah berubah agar ListView memperbarui tampilan
            adapter.notifyDataSetChanged();

            // Tampilkan Toast Sukses
            Toast.makeText(DashboardActivity.this, "Data Mahasiswa berhasil ditambahkan!", Toast.LENGTH_SHORT).show();

            // Kosongkan form input agar siap digunakan kembali
            etNim.setText("");
            etNama.setText("");
            etProdi.setText("");
            etKelas.setText("");
            etAlamat.setText("");
            etEmail.setText("");
        });

        // 5. Aksi Tombol "Logout"
        btnLogout.setOnClickListener(v -> {
            // Hapus status isLoggedIn pada SharedPreferences
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putBoolean(KEY_IS_LOGGED_IN, false);
            editor.apply();

            Toast.makeText(DashboardActivity.this, "Anda berhasil Logout!", Toast.LENGTH_SHORT).show();

            // Pindah kembali ke Halaman Login (LoginActivity)
            Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
