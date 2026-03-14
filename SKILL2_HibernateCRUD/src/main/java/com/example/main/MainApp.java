package com.example.main;

import com.example.dao.ProductDAO;
import com.example.entity.Product;

public class MainApp {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        Product p1 = new Product("Laptop", "Dell Laptop", 55000, 10);
        dao.saveProduct(p1);

        Product p2 = new Product("Phone", "Samsung Phone", 30000, 20);
        dao.saveProduct(p2);

        Product product = dao.getProduct(1);
        System.out.println("Product Name: " + product.getName());

        product.setPrice(50000);
        dao.updateProduct(product);

        dao.deleteProduct(2);

        System.out.println("CRUD Operations Completed");
    }
}