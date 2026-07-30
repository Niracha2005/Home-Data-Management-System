package com.springboot.repository;

import com.springboot.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    
    // หาผู้ใช้ด้วยชื่อผู้ใช้ (name field)
    Optional<User> findByName(String name);
    
    // หาผู้ใช้ด้วยอีเมล
    Optional<User> findByEmail(String email);
    
    // ตรวจสอบว่าชื่อผู้ใช้ถูกใช้แล้วหรือไม่
    boolean existsByName(String name);
    
    // ตรวจสอบว่าอีเมลถูกใช้แล้วหรือไม่
    boolean existsByEmail(String email);
    
    // หาผู้ใช้ที่ยังใช้งานอยู่
    List<User> findByIsActiveTrue();
    
    // นับจำนวนผู้ใช้ที่ยังใช้งานอยู่
    long countByIsActiveTrue();
    
    // หาผู้ใช้ตามชื่อ อีเมล
    List<User> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(String name, String email);
}