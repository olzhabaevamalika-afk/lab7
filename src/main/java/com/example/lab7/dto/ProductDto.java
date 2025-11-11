package com.example.lab7.dto;


import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ProductDto {
    private Long id;
    private String productName;
    private String productDescription;
    private int price;
    private String manufacturer;
}
