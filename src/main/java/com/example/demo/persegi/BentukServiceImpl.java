package com.example.demo.persegi;

import org.springframework.stereotype.Service;

@Service // Menandakan ini adalah komponen Service (Logika Bisnis)
public class BentukServiceImpl implements BentukService {

    @Override
    public HasilBentuk hitungDetailBentuk(double p, double l) {
        
        // Logika Bisnis
        String tipe;
        if (p == l) {
            tipe = "Bujur sangkar";
        } else {
            tipe = "Persegi Panjang";
        }

        double keliling = 2 * (p + l);
        double luas = p * l;

        // Membuat objek hasil
        return new HasilBentuk(p, l, tipe, keliling, luas);
    }
}