package com.real.commerce.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.real.commerce.schema.Product;


@Repository
public interface ProductRepository extends JpaRepository<Product, Long>{
    
    List<Product> findByCategory(Long category);

    @Query("SELECT p FROM Product p JOIN FETCH p.category where p.id = :id")
    List<Product> findProductWithDetaildById(Long id);
}
