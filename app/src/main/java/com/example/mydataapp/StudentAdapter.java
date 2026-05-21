package com.example.mydataapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class StudentAdapter extends ArrayAdapter<Student> {

    private final Context context;

    public StudentAdapter(Context context, ArrayList<Student> studentList) {
        super(context, R.layout.item_student, studentList);
        this.context = context;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // Ambil data untuk posisi ini
        Student student = getItem(position);

        // Cek jika converter view bisa digunakan kembali, jika tidak lakukan inflate layout baru
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_student, parent, false);
        }

        // Cari elemen visual di dalam item_student.xml
        TextView tvItemName = convertView.findViewById(R.id.tvItemName);
        TextView tvItemNim = convertView.findViewById(R.id.tvItemNim);
        TextView tvItemProgramStudi = convertView.findViewById(R.id.tvItemProgramStudi);
        TextView tvItemKelas = convertView.findViewById(R.id.tvItemKelas);
        TextView tvItemEmail = convertView.findViewById(R.id.tvItemEmail);
        TextView tvItemAlamat = convertView.findViewById(R.id.tvItemAlamat);

        // Isi data mahasiswa ke komponen visual
        if (student != null) {
            tvItemName.setText(student.getNama());
            tvItemNim.setText("NIM: " + student.getNim());
            tvItemProgramStudi.setText("Program Studi: " + student.getProdi());
            tvItemKelas.setText("Kelas: " + student.getKelas());
            tvItemEmail.setText("Email: " + student.getEmail());
            tvItemAlamat.setText("Alamat: " + student.getAlamat());
        }

        return convertView;
    }
}
