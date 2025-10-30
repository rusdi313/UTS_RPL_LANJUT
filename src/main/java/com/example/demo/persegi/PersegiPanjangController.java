package com.example.demo.persegi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller; // <-- Ganti dari @RestController
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller // <-- Perhatikan, bukan @RestController
@RequestMapping("/persegi")
public class PersegiPanjangController {

    private final BentukService bentukService;

    @Autowired
    public PersegiPanjangController(BentukService bentukService) {
        this.bentukService = bentukService;
    }

    /**
     * Method ini untuk MENAMPILKAN halaman form.
     * Saat user membuka /persegi/kalkulator, method ini dijalankan.
     */
    @GetMapping("/kalkulator")
    public String tampilkanForm() {
        // "kalkulator" adalah nama file kalkulator.html
        return "kalkulator"; 
    }

    /**
     * Method ini untuk MEMPROSES form setelah tombol "Hitung" diklik.
     * Sesuai dengan <form th:action="@{/persegi/hitung}" method="post">
     */
    @PostMapping("/hitung")
    public String prosesHitung(
            @RequestParam("p") double panjang,
            @RequestParam("l") double lebar,
            Model model) { // Model adalah pembawa data ke HTML
        
        // 1. Panggil service (logika tidak berubah)
        HasilBentuk hasilPerhitungan = bentukService.hitungDetailBentuk(panjang, lebar);

        // 2. Kirim data hasil perhitungan ke HTML
        model.addAttribute("hasil", hasilPerhitungan);

        // 3. Tampilkan kembali halaman "kalkulator.html" (sekarang dengan data hasil)
        return "kalkulator";
    }
}