package com.springboot.repository;

import com.springboot.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
    // ใช้แค่ findAll() จาก JpaRepository
}
