package com.example.lab7.services.impl;



import com.example.lab7.dto.ProductDto;
import com.example.lab7.models.Product;
import com.example.lab7.repositories.ProductRepository;
import com.example.lab7.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Override
    public List<ProductDto> getProducts(){
        List<Product> products = productRepository.findAll();

        List<ProductDto> productDtoList = new ArrayList<>();

        products.forEach(product-> {
            ProductDto dto = toDto(product);

            productDtoList.add(dto);
        });
        return productDtoList;
    }

    @Override
    public ProductDto addProduct(ProductDto dto){
        Product product = toEntity(dto);

        Product createdProduct = toDto(createdProduct);

        return createdProductDto;
    }

    @Override
    public ProductDto getProduct(Long id){
        Product product = productRepository.findById(id).orElse(null);

        if(Objects.isNull(product)){
            return null;
        }
        ProductDto dto = toDto(product);
        return dto;
    }

    @Override
    public ProductDto updateProduct(Long id, ProductDto dto){

        ProductDto chackProduct = getProduct(id);

        if(Objects.isNull(checkProduct)){
            return null;
        }
        Product product = toEntity(dto);

        Product updatedProduct = productRepository.save(product);
        ProductDto updatedProductDto = toDto(updatedProduct);
        return updatedProductDto;

    }

    @Override
    public boolean deleteProduct(Long id){
        ProductDto checkProduct = getProduct(id);
        if(Objects.isNull(checkProduct)){
            return false;
        }
        productRepository.deleteById(id);
        return true;
    }
    private ProductDto toDto(Product product){
        ProductDto productDto = ProductDto
                .builder()
                .id(product.getId())
                .productName(product.getName())
                .productDescription(product.getDescription())
                .price(product.getPrice())
                .manufacturer(product.getManufacturer())
                .build();
        return productDto;
    }
    private Product toEntity(ProductDto dto){
        Product product = new Product();
        product.setId(dto.getId());
        product.setName(dto.getProductName());
        product.setDescription(dto.getProductDescription());
        product.setPrice(dto.getPrice());
        product.setManufacturer(dto.getManufacturer());
        return product;
    }




}
