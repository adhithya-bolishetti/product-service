package com.stschool.ecommerce.productservice.repository;

import com.stschool.ecommerce.productservice.document.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface ProductRepository extends MongoRepository<Product, String> {
    Optional<Product> findByName(String name);
}
