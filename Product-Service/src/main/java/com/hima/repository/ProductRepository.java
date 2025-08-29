package com.hima.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.hima.model.Product;

public interface ProductRepository extends MongoRepository<Product, String>{

}
