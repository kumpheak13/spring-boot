package com.example.spring_demo.model.service;


import com.example.spring_demo.model.Product;
import com.example.spring_demo.model.dto.CreateProductDto;
import com.example.spring_demo.model.dto.UpdateProductDto;
import com.example.spring_demo.model.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{
    private final ProductRepository productRepository;
    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product addNewProduct(CreateProductDto createProductDto) {
        Product product = new Product();
        product.setProductName(createProductDto.productName());
        product.setProductDescription(createProductDto.description());
        product.setThumbnail(createProductDto.thumbnail());
        product.setExpiredDate(createProductDto.expiredDate());

        // save product to database
        return productRepository.save(product);
    }

    @Override
    public Product updateProductById(Integer id, UpdateProductDto updateProductDto) {
        Product product = productRepository.findProductById(id);
        if (product==null){
            throw new RuntimeException("Product is not Found");
        }
        product.setProductName(updateProductDto.productName());
        product.setProductDescription(updateProductDto.description());
        product.setCreatedDate(updateProductDto.createDate());
        product.setExpiredDate(updateProductDto.expiredDate());
        product.setThumbnail(updateProductDto.thumbnail());
        return productRepository.save(product);
    }
}
