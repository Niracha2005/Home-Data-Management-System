package com.springboot.model;

import jakarta.persistence.*;

@Entity
@Table(name = "house_images")
public class HouseImage {//รองรับอัปโหลดหลายรูป
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "houseImage_id")
    private Integer id;
    
    @Column(name = "file_name", nullable = false)
    private String fileName;
    
    @Column(name = "file_path", nullable = false)
    private String filePath;
    
    
    @Column(name = "is_main", nullable = false)
    private boolean isMain = false;
    
    @Column(name = "image_type")
    private String imageType; // MAIN, THUMBNAIL, ADDITIONAL
    
    // Many-to-One: HouseImage -> House
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "house_id", nullable = false)
    private House house;
    
    // Constructors
    public HouseImage() {}
    
    public HouseImage(String fileName, String filePath, House house) {
        this.fileName = fileName;
        this.filePath = filePath;
        this.house = house;
    }

    public String getImageType() {
        return imageType;
    }
    
    public void setImageType(String imageType) {
        this.imageType = imageType;
    }

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public void setMain(boolean isMain) {
		this.isMain = isMain;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public Boolean getIsMain() {
		return isMain;
	}

	public void setIsMain(Boolean isMain) {
		this.isMain = isMain;
	}

	public House getHouse() {
		return house;
	}

	public void setHouse(House house) {
		this.house = house;
	}
    
    
}
