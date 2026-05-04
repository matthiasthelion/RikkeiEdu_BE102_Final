package org.example.models;

import java.text.DecimalFormat;

public class Product {
    private int id;
    private String name;
    private String brand;
    private double price;
    private int stock;

    public Product() {
    }

    public Product(int id, String name, String brand, double price, int stock) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.stock = stock;
    }

    public Product(String name, String brand, double price, int stock) {
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.stock = stock;
    }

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


    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getFormattedPrice(){
        DecimalFormat df = new DecimalFormat("###,###,###");
        return df.format(price).replace(',', ' ') + " VND";
    }

    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat("###,###,###");
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", brand='" + brand + '\'' +
                ", price=" + df.format(price).replace(',', ' ') +
                " VND, stock=" + stock +
                '}';
    }
}
