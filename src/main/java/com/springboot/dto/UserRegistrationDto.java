package com.springboot.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

//สำหรับสมัครสมาชิก
public class UserRegistrationDto {
    @NotBlank(message = "ชื่อผู้ใช้ไม่สามารถเว้นว่างได้")
    @Size(min = 3, max = 50, message = "ชื่อผู้ใช้ต้องมี 3-50 ตัวอักษร")
    private String name;
    
    @NotBlank(message = "อีเมลไม่สามารถเว้นว่างได้")
    @Email(message = "รูปแบบอีเมลไม่ถูกต้อง")
    private String email;
    
    @NotBlank(message = "รหัสผ่านไม่สามารถเว้นว่างได้")
    @Size(min = 6, max = 100, message = "รหัสผ่านต้องมี 6-100 ตัวอักษร")
    private String password;
    
    @NotBlank(message = "ยืนยันรหัสผ่านไม่สามารถเว้นว่างได้")
    private String confirmPassword;
    
    private String firstName;
    private String lastName;
    
    @Pattern(regexp = "^[0-9]{10}$", message = "เบอร์โทรต้องเป็นตัวเลข 10 หลัก")
    private String phoneNumber;

    // Constructors
    public UserRegistrationDto() {}

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public String getConfirmPassword() { return confirmPassword; }
    public void setConfirmPassword(String confirmPassword) { this.confirmPassword = confirmPassword; }
    
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
}
