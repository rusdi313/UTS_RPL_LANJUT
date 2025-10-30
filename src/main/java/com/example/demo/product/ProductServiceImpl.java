package com.example.demo.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service // Menandakan ini adalah Service
public class ProductServiceImpl implements ProductService {

    @Autowired // Spring akan otomatis menyuntikkan (inject) repository
    private ProductRepository productRepository;

    @Override
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    @Override
    public Product updateProduct(Long id, Product productDetails) {
        // Cari produk yang ada
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        // Update nilainya
        existingProduct.setName(productDetails.getName());
        existingProduct.setPrice(productDetails.getPrice());
        
        // Simpan
        return productRepository.save(existingProduct);
    }

    @Override
    public void deleteProduct(Long id) {
        // Cek dulu apakah produknya ada
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product not found with id: " + id);
        }
        productRepository.deleteById(id);
    }
}