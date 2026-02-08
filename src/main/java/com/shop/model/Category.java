package com.shop.model;

public class Category {

    private int id;
    private String name;

    // ✅ No-argument constructor (mandatory for beans)
    public Category() {
    }

    // ✅ Parameterized constructor (optional but useful)
    public Category(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // ✅ Getters & Setters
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
}
