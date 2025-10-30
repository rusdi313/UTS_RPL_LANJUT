package com.example.demo.product;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    
    Product createProduct(Product product);        // CREATE
    List<Product> getAllProducts();                // READ (All)
    Optional<Product> getProductById(Long id);     // READ (One)
    Product updateProduct(Long id, Product productDetails); // UPDATE
    void deleteProduct(Long id);                   // DELETE

}