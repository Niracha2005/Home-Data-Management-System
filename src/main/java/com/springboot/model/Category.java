package com.springboot.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "categories")
public class Category {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="category_id")
	private Integer id;

	@Column(name="category_name",nullable = false, unique = true)
	
	private String name;

	@Column(columnDefinition = "TEXT")
	private String description;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private CategoryType type = CategoryType.SINGLE_HOUSE;

	// One-to-Many: Category -> Houses
	@OneToMany(mappedBy = "category", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<House> houses = new ArrayList<>();

	public enum CategoryType {
	    SINGLE_HOUSE("บ้านเดี่ยว"),
	    TWIN_HOUSE("บ้านแฝด"),
	    TOWNHOUSE("ทาวน์เฮาส์"),
	    CONDO("คอนโด");

	    private final String displayName;

	    CategoryType(String displayName) {
	        this.displayName = displayName;
	    }

	    public String getDisplayName() {
	        return displayName;
	    }
	}

	// Constructors
	public Category() {
	}

	public Category(String name, CategoryType type) {
		this.name = name;
		this.type = type;
	}

	

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public CategoryType getType() {
		return type;
	}

	public void setType(CategoryType type) {
		this.type = type;
	}

	public List<House> getHouses() {
		return houses;
	}

	public void setHouses(List<House> houses) {
		this.houses = houses;
	}
	
	
}
