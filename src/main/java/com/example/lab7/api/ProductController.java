package com.example.lab7.api;


import com.example.lab7.dto.ProductDto;
import com.example.lab7.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/product")
public class ProductController {
    private final ProductService productService;

    @GetMapping
    public ResponseEntity<?> getProducts(){
        List<ProductDto> productDtoList = productService.getProducts();

        if(productDtoList.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }else{
            return new ResponseEntity.ok(productDtoList);
        }
    }
    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getProducts(@PathVariable(value = "id") Long id){
        ProductDto productDto = productService.getProduct(id);

        if(Objects.isNull(productDto)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }else{
            return ResponseEntity.ok(productDto);

        }
        }

    @PostMapping
    public ResponseEntity<?> addProduct(@RequestBody ProductDto productDto){
        ProductDto createdProductDto = productService.addProduct(productDto);
        return new ResponseEntity<>(createdProductDto, HttpStatus.CREATED);

    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable(value = "id")
                                           Long id, @RequestBody ProductDto){

    }






}
