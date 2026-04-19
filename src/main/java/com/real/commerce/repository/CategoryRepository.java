package com.real.commerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.real.commerce.schema.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long>{

    
} 