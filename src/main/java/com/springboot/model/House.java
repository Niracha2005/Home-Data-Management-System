package com.springboot.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "houses")
public class House {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "house_id")
    private Integer id;
    
    @Column(name="house_title",nullable = false)
    
    private String title;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @Column(nullable = false)
    private Double price;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private HouseType type = HouseType.SALE;
    
    @Column(nullable = false)
    private String address;
    
    @Column(name = "province")
    private String province;
    
    @Column(name = "district")
    private String district;//อำเภอ/เขต
    
    @Column(name = "sub_district")
    private String subDistrict;//ตำบล/แขวง
    
    @Column(name = "postal_code")
    private String postalCode;//รหัสไปรษณีย์
    
    
    @Column(name = "bedrooms")
    private Integer bedrooms;
    
    @Column(name = "bathrooms")
    private Integer bathrooms;
    
    @Column(name = "area_size")
    private Double areaSize; // ขนาดพื้นที่ ตารางเมตร
    
    @Column(name = "parking_spaces")
    private Integer parkingSpaces;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private HouseStatus status = HouseStatus.APPROVED;
    
    @Column(name = "view_count")
    private Long viewCount = 0L; //จำนวนการเข้าชม
    
    @Column(name = "featured")
    private Boolean featured = false; // บ้านแนะนำ
    
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Many-to-One: House -> User
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    // Many-to-One: House -> Category
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;
    
    // One-to-Many: House -> HouseImages
    @OneToMany(mappedBy = "house", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<HouseImage> images = new ArrayList<>();
    
    // One-to-Many: House -> Favorites
    @OneToMany(mappedBy = "house", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Favorite> favorites = new ArrayList<>();
    
    // One-to-Many: House -> Messages
    @OneToMany(mappedBy = "house", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ContactMessage> messages = new ArrayList<>();
    
    public enum HouseType {
        SALE("ซื้อ"), RENT("ให้เช่า");
        
        private final String displayName;
        
        HouseType(String displayName) {
            this.displayName = displayName;
        }
        
        public String getDisplayName() {
            return displayName;
        }
    }
    
    public enum HouseStatus {
        PENDING("รออนุมัติ"), 
        APPROVED("อนุมัติแล้ว"), 
        REJECTED("ถูกปฏิเสธ"),
        SOLD("ขายแล้ว"),
        RENTED("ให้เช่าแล้ว");
        
        private final String displayName;
        
        HouseStatus(String displayName) {
            this.displayName = displayName;
        }
        
        public String getDisplayName() {
            return displayName;
        }
    }
    
    // Constructors
    public House() {}
    
    public House(String title, String description, Double price, HouseType type, String address, User user) {
        this.title = title;
        this.description = description;
        this.price = price;
        this.type = type;
        this.address = address;
        this.user = user;
    }

	

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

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

	public HouseType getType() {
		return type;
	}

	public void setType(HouseType type) {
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

	public HouseStatus getStatus() {
		return status;
	}

	public void setStatus(HouseStatus status) {
		this.status = status;
	}

	public Long getViewCount() {
		return viewCount;
	}

	public void setViewCount(Long viewCount) {
		this.viewCount = viewCount;
	}

	public Boolean getFeatured() {
		return featured;
	}

	public void setFeatured(Boolean featured) {
		this.featured = featured;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

	public List<HouseImage> getImages() {
		return images;
	}

	public void setImages(List<HouseImage> images) {
		this.images = images;
	}

	public List<Favorite> getFavorites() {
		return favorites;
	}

	public void setFavorites(List<Favorite> favorites) {
		this.favorites = favorites;
	}

	public List<ContactMessage> getMessages() {
		return messages;
	}

	public void setMessages(List<ContactMessage> messages) {
		this.messages = messages;
	}
    
    
}
