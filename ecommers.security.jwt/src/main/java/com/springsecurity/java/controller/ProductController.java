package com.springsecurity.java.controller;

import com.springsecurity.java.dto.ProductRequestDto;
import com.springsecurity.java.dto.ProductResponseDto;
import com.springsecurity.java.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/api/products")

@RequiredArgsConstructor
public class ProductController {
    private final ProductService service;

    @PostMapping

    public ResponseEntity<ProductResponseDto>
    save(

            @RequestBody
            ProductRequestDto request
    ) {

        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(request));
    }


    @GetMapping

    public ResponseEntity<List<ProductResponseDto>>
    getAll() {

        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")

    public ResponseEntity<ProductResponseDto>
    getById(

            @PathVariable
            int id
    ) {

        return ResponseEntity.ok(service.getById(id));
    }


    @PutMapping("/{id}")

    public ResponseEntity<ProductResponseDto>
    update(

            @PathVariable
            int id,

            @RequestBody
            ProductRequestDto request
    ) {

        return ResponseEntity.ok(service.update(id, request));
    }



    @DeleteMapping("/{id}")

    public ResponseEntity<Void>
    deleteById(

            @PathVariable
            int id
    ) {

        service.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
