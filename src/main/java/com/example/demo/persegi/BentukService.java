package com.example.demo.persegi;

// Ini adalah Interface (Abstraksi)
// Controller akan bergantung pada ini, bukan pada implementasi langsung
public interface BentukService {
    
    /**
     * Menghitung detail bentuk berdasarkan panjang dan lebar.
     * @param p panjang
     * @param l lebar
     * @return Objek HasilBentuk yang berisi semua kalkulasi
     */
    HasilBentuk hitungDetailBentuk(double p, double l);
}