package com.example.demo.product;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity // Menandakan ini adalah tabel database
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ID akan dibuat otomatis
    private Long id;
    private String name;
    private double price;
    
    // Constructor kosong (wajib untuk JPA)
    public Product() {
    }

    // Getters
    public Long getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setPrice(double price) { this.price = price; }
}