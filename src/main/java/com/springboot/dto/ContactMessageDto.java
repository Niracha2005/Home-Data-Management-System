package com.springboot.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

//สำหรับระบบส่งข้อความติดต่อเจ้าของบ้าน
public class ContactMessageDto {
	@NotBlank(message = "ชื่อไม่สามารถเว้นว่างได้")
	private String senderName;

	@NotBlank(message = "อีเมลไม่สามารถเว้นว่างได้")
	@Email(message = "รูปแบบอีเมลไม่ถูกต้อง")
	private String senderEmail;

	@Pattern(regexp = "^[0-9]{10}$", message = "เบอร์โทรต้องเป็นตัวเลข 10 หลัก")
	private String senderPhone;

	@NotBlank(message = "ข้อความไม่สามารถเว้นว่างได้")
	@Size(max = 1000, message = "ข้อความต้องไม่เกิน 1000 ตัวอักษร")
	private String content;

	@NotNull(message = "ไม่พบข้อมูลบ้าน")
	private Integer houseId;

	// Constructors
	public ContactMessageDto() {
	}

	// Getters and Setters
	public String getSenderName() {
		return senderName;
	}

	public void setSenderName(String senderName) {
		this.senderName = senderName;
	}

	public String getSenderEmail() {
		return senderEmail;
	}

	public void setSenderEmail(String senderEmail) {
		this.senderEmail = senderEmail;
	}

	public String getSenderPhone() {
		return senderPhone;
	}

	public void setSenderPhone(String senderPhone) {
		this.senderPhone = senderPhone;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public Integer getHouseId() {
		return houseId;
	}

	public void setHouseId(Integer houseId) {
		this.houseId = houseId;
	}
}