package com.example.demo.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products") // Base URL untuk halaman web kita
public class ProductController {

    @Autowired
    private ProductService productService;

    /**
     * READ (All) + Menampilkan Form
     * Menampilkan halaman utama yang berisi daftar produk dan form untuk menambah produk baru.
     */
    @GetMapping
    public String showProductPage(Model model) {
        // 1. Mengirim daftar semua produk ke HTML
        model.addAttribute("products", productService.getAllProducts());
        
        // 2. Mengirim objek 'Product' kosong untuk diisi oleh form 'Create'
        model.addAttribute("product", new Product()); 
        
        return "product_manager"; // Nama file HTML: product_manager.html
    }

    /**
     * CREATE dan UPDATE
     * Method ini menangani 'save' dari form.
     * Jika produk memiliki ID, ini adalah UPDATE.
     * Jika produk TIDAK memiliki ID, ini adalah CREATE.
     */
    @PostMapping("/save")
    public String saveProduct(@ModelAttribute("product") Product product) {
        if (product.getId() != null) {
            // Ini adalah UPDATE
            productService.updateProduct(product.getId(), product);
        } else {
            // Ini adalah CREATE
            productService.createProduct(product);
        }
        return "redirect:/products"; // Kembali ke halaman utama
    }

    /**
     * Menyiapkan form untuk UPDATE
     * Saat link "Edit" diklik, method ini mengambil data produk
     * dan menampilkan halaman yang sama, TAPI dengan form yang sudah terisi.
     */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        // 1. Ambil produk yang mau diedit
        Product product = productService.getProductById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid product Id:" + id));

        // 2. Mengirim produk itu ke form untuk di-edit
        model.addAttribute("product", product);
        
        // 3. Kirim juga semua daftar produk (untuk ditampilkan di tabel)
        model.addAttribute("products", productService.getAllProducts());
        
        return "product_manager"; // Tetap di halaman yang sama
    }

    /**
     * DELETE
     * Saat link "Delete" diklik.
     */
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "redirect:/products"; // Kembali ke halaman utama
    }
}