package com.example.MyBookshelf.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.MyBookshelf.Model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long>{
    
}
