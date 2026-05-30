package com.example.aopdemo.service;

import org.springframework.stereotype.Service;

@Service
public class ProductService {

    public String addProduct(String productName) {
        // This business action must be blocked for non-admin users.
        return "Added product: " + productName;
    }

    public String getProduct(String productName) {
        return "Product: " + productName;
    }
}

