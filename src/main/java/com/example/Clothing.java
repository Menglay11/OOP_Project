package com.example;

public class Clothing {
    private String size;
    private String color;
    private int stock;

    public Clothing(String size, String color, int stock) {
        this.size = size;
        this.color = color;
        this.stock = stock;
    }

    public String getSize() {
        return size;
    }

    public String getColor() {
        return color;
    }

    public int getStock() {
        return stock;
    }

    public void setSize(String size) {
        if (size == null || size.isEmpty()) {
            throw new IllegalArgumentException("Size cannot be null or empty");
        }
        this.size = size;
    }

    public void setColor(String color) {
        if (color == null || color.isEmpty()) {
            throw new IllegalArgumentException("Color cannot be null or empty");
        }
        this.color = color;
    }

    public void setMaterial(String material) {
        if (material == null || material.isEmpty()) {
            throw new IllegalArgumentException("Material cannot be null or empty");
        }
        this.material = material;
    }
    
}
