package com.example.demo.persegi;

// Ini adalah DTO (Data Transfer Object) atau POJO
// Tugasnya hanya membawa data hasil kalkulasi
public class HasilBentuk {

    private double inputPanjang;
    private double inputLebar;
    private String tipeBentuk;
    private double keliling;
    private double luas;

    public HasilBentuk(double inputPanjang, double inputLebar, String tipeBentuk, double keliling, double luas) {
        this.inputPanjang = inputPanjang;
        this.inputLebar = inputLebar;
        this.tipeBentuk = tipeBentuk;
        this.keliling = keliling;
        this.luas = luas;
    }

    // Getters (wajib ada agar Spring bisa mengubahnya jadi JSON)
    public double getInputPanjang() {
        return inputPanjang;
    }

    public double getInputLebar() {
        return inputLebar;
    }

    public String getTipeBentuk() {
        return tipeBentuk;
    }

    public double getKeliling() {
        return keliling;
    }

    public double getLuas() {
        return luas;
    }
}