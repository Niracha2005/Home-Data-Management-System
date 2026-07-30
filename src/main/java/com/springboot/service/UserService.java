package com.springboot.service;

import com.springboot.model.User;
import com.springboot.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // =======================
    // Basic CRUD
    // =======================
    public User save(User user) {
        if (user.getCreatedAt() == null) {
            user.setCreatedAt(LocalDateTime.now());
        }
        user.setUpdatedAt(LocalDateTime.now());
        return userRepository.save(user);
    }

    public User update(User user) {
        user.setUpdatedAt(LocalDateTime.now());
        return userRepository.save(user);
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User findUserById(Integer userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("ไม่พบผู้ใช้"));
    }

    public boolean existsByName(String name) {
        return userRepository.existsByName(name);
    }

    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    public long count() {
        return userRepository.count();
    }

    public long countActiveUsers() {
        return userRepository.countByIsActiveTrue();
    }

    // =======================
    // Role & Status
    // =======================
    
    //ระงับ
    public User toggleUserStatus(Integer userId) {
        User user = findUserById(userId);
        user.setIsActive(!user.getIsActive());
        return update(user);
    }

    public User setAdminRole(Integer userId) {
        User user = findUserById(userId);
        user.setRole(User.Role.ADMIN);
        return update(user);
    }

    public User removeAdminRole(Integer userId) {
        User user = findUserById(userId);
        user.setRole(User.Role.USER);
        return update(user);
    }

    // =======================
    // User creation & registration
    // =======================
    public User createUser(String name, String email, String password, String firstName, String lastName, String phoneNumber) {
        if (existsByName(name)) throw new RuntimeException("ชื่อผู้ใช้นี้ถูกใช้แล้ว");
        if (existsByEmail(email)) throw new RuntimeException("อีเมลนี้ถูกใช้แล้ว");

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setPhoneNumber(phoneNumber);
        user.setRole(User.Role.USER);
        user.setIsActive(true);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }

    // =======================
    // Profile & update
    // =======================
    public User updateProfile(Integer userId, String firstName, String lastName, String phoneNumber) {
        User user = findUserById(userId);

        if (firstName != null && !firstName.trim().isEmpty()) user.setFirstName(firstName.trim());
        if (lastName != null && !lastName.trim().isEmpty()) user.setLastName(lastName.trim());
        if (phoneNumber != null && !phoneNumber.trim().isEmpty()) user.setPhoneNumber(phoneNumber.trim());

        user.setUpdatedAt(LocalDateTime.now());
        return userRepository.save(user);
    }

    // =======================
    // Password
    // =======================
    
    /**
     * เปลี่ยนรหัสผ่านโดยผู้ใช้เอง (ต้องยืนยันรหัสผ่านเดิม)
     * @param userId ID ของผู้ใช้
     * @param currentPassword รหัสผ่านเดิมที่ต้องการตรวจสอบ
     * @param newPassword รหัสผ่านใหม่
     * @return User object ที่อัปเดตแล้ว
     * @throws RuntimeException ถ้ารหัสผ่านเดิมไม่ถูกต้องหรือรหัสผ่านใหม่เหมือนเดิม
     */
    public User changePassword(Integer userId, String currentPassword, String newPassword) {
        User user = findUserById(userId);
        
        // ตรวจสอบรหัสผ่านเดิม
        if (!passwordEncoder.matches(currentPassword, user.getPassword())) {
            throw new RuntimeException("รหัสผ่านเดิมไม่ถูกต้อง");
        }
        
        // ตรวจสอบว่ารหัสผ่านใหม่ไม่เหมือนรหัสผ่านเดิม
        if (passwordEncoder.matches(newPassword, user.getPassword())) {
            throw new RuntimeException("รหัสผ่านใหม่ต้องไม่เหมือนรหัสผ่านเดิม");
        }
        
        // เข้ารหัสและบันทึกรหัสผ่านใหม่
        user.setPassword(passwordEncoder.encode(newPassword));
        user.setUpdatedAt(LocalDateTime.now());
        
        return userRepository.save(user);
    }
    
    /**
     * แอดมินตั้งรหัสผ่านให้ผู้ใช้ (ไม่ต้องตรวจสอบรหัสผ่านเดิม)
     * @param userId ID ของผู้ใช้
     * @param newPassword รหัสผ่านใหม่
     * @return User object ที่อัปเดตแล้ว
     */
    public User setPasswordByAdmin(Integer userId, String newPassword) {
        User user = findUserById(userId);
        user.setPassword(passwordEncoder.encode(newPassword));
        return update(user);
    }

    public User authenticateUser(String usernameOrEmail, String password) {
        Optional<User> optionalUser = findByUsernameOrEmail(usernameOrEmail);
        
        if (!optionalUser.isPresent()) {
            return null; // ไม่พบผู้ใช้
        }
        
        User user = optionalUser.get();
        
        // ตรวจสอบรหัสผ่านก่อน
        if (!passwordEncoder.matches(password, user.getPassword())) {
            return null; // รหัสผ่านผิด
        }
        
        // รหัสผ่านถูก แต่บัญชีถูกระงับ
        if (!user.getIsActive()) {
            throw new RuntimeException("ACCOUNT_SUSPENDED");
        }
        
        return user; // ✅ ทุกอย่างผ่าน
    }

    // 
    public Optional<User> findByUsernameOrEmail(String usernameOrEmail) {
        Optional<User> userByName = userRepository.findByName(usernameOrEmail);
        if (userByName.isPresent()) return userByName;
        return userRepository.findByEmail(usernameOrEmail);
    }
    
    // =======================
    // Utilities
    // =======================
    public List<User> searchUsers(String str) {
        return userRepository.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(str, str);
    }
    
    // =======================
    // Admin Authentication
    // =======================
    public User authenticateAdmin(String email, String password) {
        Optional<User> optionalUser = userRepository.findByEmail(email);
        
        if (!optionalUser.isPresent()) {
            throw new RuntimeException("ไม่พบผู้ใช้ด้วยอีเมลนี้");
        }
        
        User user = optionalUser.get();
        
        // ตรวจสอบว่าเป็น Admin
        if (user.getRole() != User.Role.ADMIN) {
            throw new RuntimeException("บัญชีนี้ไม่มีสิทธิ์ในการเข้าถึงระบบผู้ดูแล");
        }
        
        // ตรวจสอบรหัสผ่าน
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("รหัสผ่านไม่ถูกต้อง");
        }
        
        // ตรวจสอบสถานะผู้ใช้
        if (!user.getIsActive()) {
            throw new RuntimeException("บัญชีผู้ดูแลระบบถูกปิดใช้งาน");
        }
        
        return user;
    }
    
}