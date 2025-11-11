package com.example.lab7.services;

import com.example.lab7.dto.ProductDto;

import java.util.List;

public class ProductService {
    List<ProductDto> >getProducts();
    ProductDto addProduct(ProductDto dto);
    ProductDto getProduct(Long id);
    ProductDto updateProduct(Long id,ProductDto dto);
    boolean deleteProduct(Long id);

}
