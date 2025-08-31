package com.example.spring_demo.model.service;


import com.example.spring_demo.model.Product;
import com.example.spring_demo.model.dto.CreateProductDto;
import com.example.spring_demo.model.dto.UpdateProductDto;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();

    Product addNewProduct(CreateProductDto createProductDto);

    Product updateProductById(Integer id, UpdateProductDto updateProductDto );
}