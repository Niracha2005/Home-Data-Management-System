package com.springboot.dto;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

//สำหรับฟอร์มลงประกาศบ้าน
public class HouseCreateDto {
	@NotBlank(message = "หัวข้อประกาศไม่สามารถเว้นว่างได้")
	@Size(max = 200, message = "หัวข้อต้องไม่เกิน 200 ตัวอักษร")
	private String title;

	@NotBlank(message = "รายละเอียดไม่สามารถเว้นว่างได้")
	@Size(max = 2000, message = "รายละเอียดต้องไม่เกิน 2000 ตัวอักษร")
	private String description;

	@NotNull(message = "ราคาไม่สามารถเว้นว่างได้")
	@DecimalMin(value = "0.0", inclusive = false, message = "ราคาต้องมากกว่า 0")
	private Double price;

	@NotBlank(message = "ประเภทไม่สามารถเว้นว่างได้")
	private String type; // SALE, RENT

	@NotBlank(message = "ที่อยู่ไม่สามารถเว้นว่างได้")
	private String address;

	private String province;
	private String district;
	private String subDistrict;
	private String postalCode;

	private Double latitude;
	private Double longitude;

	@Min(value = 1, message = "จำนวนห้องนอนต้องอย่างน้อย 1 ห้อง")
	private Integer bedrooms;

	@Min(value = 1, message = "จำนวนห้องน้ำต้องอย่างน้อย 1 ห้อง")
	private Integer bathrooms;

	@DecimalMin(value = "1.0", message = "ขนาดพื้นที่ต้องอย่างน้อย 1 ตร.ม.")
	private Double areaSize;

	private Integer parkingSpaces;
	private Integer categoryId;

	// สำหรับอัปโหลดรูป
	private List<MultipartFile> imageFiles;

	// Constructors
	public HouseCreateDto() {
	}

	// Getters and Setters
	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getProvince() {
		return province;
	}

	public void setProvince(String province) {
		this.province = province;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public String getSubDistrict() {
		return subDistrict;
	}

	public void setSubDistrict(String subDistrict) {
		this.subDistrict = subDistrict;
	}

	public String getPostalCode() {
		return postalCode;
	}

	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}

	public Double getLatitude() {
		return latitude;
	}

	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}

	public Double getLongitude() {
		return longitude;
	}

	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}

	public Integer getBedrooms() {
		return bedrooms;
	}

	public void setBedrooms(Integer bedrooms) {
		this.bedrooms = bedrooms;
	}

	public Integer getBathrooms() {
		return bathrooms;
	}

	public void setBathrooms(Integer bathrooms) {
		this.bathrooms = bathrooms;
	}

	public Double getAreaSize() {
		return areaSize;
	}

	public void setAreaSize(Double areaSize) {
		this.areaSize = areaSize;
	}

	public Integer getParkingSpaces() {
		return parkingSpaces;
	}

	public void setParkingSpaces(Integer parkingSpaces) {
		this.parkingSpaces = parkingSpaces;
	}

	public Integer getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Integer categoryId) {
		this.categoryId = categoryId;
	}

	public List<MultipartFile> getImageFiles() {
		return imageFiles;
	}

	public void setImageFiles(List<MultipartFile> imageFiles) {
		this.imageFiles = imageFiles;
	}
}