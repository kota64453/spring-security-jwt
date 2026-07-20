package com.springsecurity.java.dto;

import lombok.Data;

@Data
public class ProductResponseDto {

    private Integer id;

    private String name;

    private Double price;

    private String description;

    private String imageUrl;

    private Double rating;

    private String category;

    private boolean available;
}