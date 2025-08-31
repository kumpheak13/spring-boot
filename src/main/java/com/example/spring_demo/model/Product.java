package com.example.spring_demo.model;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Table (name = "products")
@Data

public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String productName;
    private String productDescription;
    private String thumbnail;
    private Date createdDate;
    private Date expiredDate;
}

