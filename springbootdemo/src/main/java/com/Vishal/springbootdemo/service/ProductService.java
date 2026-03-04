package com.Vishal.springbootdemo.service;

import com.Vishal.springbootdemo.Modal.Product;

import java.util.List;

public interface ProductService {
    Product saveProduct(Product product);

    List<Product> getAllProducts();

    Product getProductById(Integer id);

    Product updateProduct(Integer id, Product product);

    void deleteProductById(Integer id);
}
