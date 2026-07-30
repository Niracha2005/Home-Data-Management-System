package com.springboot.dto;

import jakarta.validation.constraints.NotBlank;
//สำหรับการเข้าสู่ระบบ
public class UserLoginDto {
    @NotBlank(message = "ชื่อผู้ใช้หรืออีเมลไม่สามารถเว้นว่างได้")
    private String usernameOrEmail;
    
    @NotBlank(message = "รหัสผ่านไม่สามารถเว้นว่างได้")
    private String password;

    // Constructors
    public UserLoginDto() {}

    // Getters and Setters
    public String getUsernameOrEmail() { return usernameOrEmail; }
    public void setUsernameOrEmail(String usernameOrEmail) { this.usernameOrEmail = usernameOrEmail; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}