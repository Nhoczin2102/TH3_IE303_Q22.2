package com.th3;

public class Product {
    private String name;
    private String price;
    private String brand;
    private String note;
    private String imagePath;

    public Product(String name, String price, String brand, String note, String imagePath) {
        this.name = name;
        this.price = price;
        this.brand = brand;
        this.note = note;
        this.imagePath = imagePath;
    }

    public String getName() { return name; }
    public String getPrice() { return price; }
    public String getBrand() { return brand; }
    public String getNote() { return note; }
    public String getImagePath() { return imagePath; }
}