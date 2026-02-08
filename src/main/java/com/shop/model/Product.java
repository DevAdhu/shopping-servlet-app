package com.shop.model;

public class Product {

    private int id;
    private String name;
    private String description;
    private double price;
    private int stock;
    private String categoryName;
    private String image;

    // ✅ No-arg constructor
    public Product() {
    }

    // ✅ Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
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

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
    public String getCategoryName() {
    	return categoryName;
    }

	public void setCategoryName(String categoryname) {
		this.categoryName = categoryname;
		
	}
	public String getImage() {
		return image;
	}
	public void setImage(String image) {
		this.image = image;
	}
}
