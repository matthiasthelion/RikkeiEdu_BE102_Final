package org.example.dao;

import org.example.models.Product;

import java.util.List;

public interface ProductDAO {
    List<Product> getAllProduct();
    Product getProductById(int id);
    void addProduct(Product product);
    void updateProduct(Product product);
    void deleteProduct(int id);
    void deleteAllProduct();
}
