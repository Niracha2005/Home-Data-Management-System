package com.springboot.dto;
//สำหรับระบบค้นหาและกรองข้อมูล
public class HouseSearchDto {
	private String keyword;
	private String type; // SALE, RENT
	private String province;
	private String district;
	private Double minPrice;
	private Double maxPrice;
	private Integer minBedrooms;
	private Integer maxBedrooms;
	private Double minAreaSize;
	private Double maxAreaSize;
	private Integer categoryId;
	private String sortBy = "createdAt"; // createdAt, price, areaSize, viewCount
	private String sortDirection = "desc"; // asc, desc
	private int page = 0;
	private int size = 12;

	// Constructors
	public HouseSearchDto() {
	}

	// Getters and Setters
	public String getKeyword() {
		return keyword;
	}

	public void setKeyword(String keyword) {
		this.keyword = keyword;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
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

	public Double getMinPrice() {
		return minPrice;
	}

	public void setMinPrice(Double minPrice) {
		this.minPrice = minPrice;
	}

	public Double getMaxPrice() {
		return maxPrice;
	}

	public void setMaxPrice(Double maxPrice) {
		this.maxPrice = maxPrice;
	}

	public Integer getMinBedrooms() {
		return minBedrooms;
	}

	public void setMinBedrooms(Integer minBedrooms) {
		this.minBedrooms = minBedrooms;
	}

	public Integer getMaxBedrooms() {
		return maxBedrooms;
	}

	public void setMaxBedrooms(Integer maxBedrooms) {
		this.maxBedrooms = maxBedrooms;
	}

	public Double getMinAreaSize() {
		return minAreaSize;
	}

	public void setMinAreaSize(Double minAreaSize) {
		this.minAreaSize = minAreaSize;
	}

	public Double getMaxAreaSize() {
		return maxAreaSize;
	}

	public void setMaxAreaSize(Double maxAreaSize) {
		this.maxAreaSize = maxAreaSize;
	}

	public Integer getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Integer categoryId) {
		this.categoryId = categoryId;
	}

	public String getSortBy() {
		return sortBy;
	}

	public void setSortBy(String sortBy) {
		this.sortBy = sortBy;
	}

	public String getSortDirection() {
		return sortDirection;
	}

	public void setSortDirection(String sortDirection) {
		this.sortDirection = sortDirection;
	}

	public int getPage() {
		return page;
	}

	public void setPage(int page) {
		this.page = page;
	}

	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}
}