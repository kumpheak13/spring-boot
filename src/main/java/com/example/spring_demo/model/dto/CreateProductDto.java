package com.example.spring_demo.model.dto;

import java.util.Date;

public record CreateProductDto (
    String productName,
    String description,
    String thumbnail,
    Date expiredDate
){}
