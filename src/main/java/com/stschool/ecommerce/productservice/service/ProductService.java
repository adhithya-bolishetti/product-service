package com.stschool.ecommerce.productservice.service;

import com.stschool.ecommerce.productservice.dto.request.ProductRequestDto;
import com.stschool.ecommerce.productservice.dto.response.ProductResponseDto;
import com.stschool.ecommerce.productservice.exception.ProductExistsException;
import com.stschool.ecommerce.productservice.exception.ProductNotFoundException;

import java.util.List;

public interface ProductService {
    ProductResponseDto save(ProductRequestDto requestDto) throws ProductExistsException;
    List<ProductResponseDto> getAll();
    ProductResponseDto getById(String id) throws ProductNotFoundException;
    ProductResponseDto update(String id, ProductRequestDto requestDto) throws ProductNotFoundException;
    void delete(String id) throws ProductNotFoundException;
}
