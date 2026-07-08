package com.springsecurity.java.service;

import com.springsecurity.java.dto.ProductRequestDto;
import com.springsecurity.java.dto.ProductResponseDto;
import com.springsecurity.java.exception.ProductExistsException;
import com.springsecurity.java.exception.ProductNotFoundException;

import java.util.List;

public interface ProductService {

    ProductResponseDto save(

            ProductRequestDto request

    ) throws ProductExistsException;

    /*
        GET ALL PRODUCTS
     */

    List<ProductResponseDto> getAll();

    /*
        GET PRODUCT BY ID
     */

    ProductResponseDto getById(

            int id

    ) throws ProductNotFoundException;

    /*
        UPDATE PRODUCT
     */

    ProductResponseDto update(

            int id,

            ProductRequestDto request

    ) throws ProductNotFoundException;

    /*
        DELETE PRODUCT
     */

    void deleteById(

            int id

    ) throws ProductNotFoundException;
}
