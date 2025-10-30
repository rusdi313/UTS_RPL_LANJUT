package com.example.demo.product;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
// JpaRepository<TipeEntity, TipeKeyID>
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Spring Data JPA akan otomatis membuatkan fungsi:
    // save()       (Create & Update)
    // findById()   (Read)
    // findAll()    (Read)
    // deleteById() (Delete)
}