package com.Vishal.springbootdemo.Repository;

import com.Vishal.springbootdemo.Modal.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product,Integer> {
}