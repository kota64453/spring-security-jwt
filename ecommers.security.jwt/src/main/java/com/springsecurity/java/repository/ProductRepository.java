package com.springsecurity.java.repository;

import com.springsecurity.java.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    boolean existsByName(String name);

    Optional<Product> findByName(String name);

    List<Product> findByCategory(String category);

    List<Product> findByAvailableTrue();

    List<Product> findByCategoryAndAvailableTrue(String category);

}