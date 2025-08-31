package com.example.spring_demo.model.dto;

import java.sql.Date;

public record UpdateProductDto(
        String productName,
        String description,
        String thumbnail,
        Date createDate,
        Date expiredDate
) {
}