package com.example.spring_demo.controller;

import com.example.spring_demo.model.Product;
import com.example.spring_demo.model.dto.CreateProductDto;
import com.example.spring_demo.model.dto.UpdateProductDto;
import com.example.spring_demo.model.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;
    @GetMapping("")
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }
    @PostMapping("/add-new-product")
    public Product addNewProduct(@RequestBody CreateProductDto createProductDto){
        return productService.addNewProduct(createProductDto);
    }
    @PutMapping("/update")
    public Product updateProduct(@RequestParam(name = "id") Integer id, @RequestBody UpdateProductDto updateProductDto){
        return productService.updateProductById(id, updateProductDto);
    }
}
