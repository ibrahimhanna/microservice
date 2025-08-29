package com.hima.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.hima.dto.ProductRequest;
import com.hima.dto.ProductResponse;
import com.hima.model.Product;
import com.hima.repository.ProductRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

	
	private final ProductRepository productRepository;

	public void createProduct(ProductRequest productRequest) {
		Product product = Product.builder()
				.name(productRequest.getName())
				.description(productRequest.getDescription())
				.price(productRequest.getPrice()).build();	
		
		productRepository.save(product);
		log.info("Product "+product.getId() +" is saved");
	}

	public  List<ProductResponse> getAllProducts() {
		List<Product> allProducts =productRepository.findAll();
		List<ProductResponse> allProductsResponse= allProducts.stream().map(p -> mapToProductResponse(p)).collect(Collectors.toList());
		return allProductsResponse;
	}
	
	
	private ProductResponse mapToProductResponse(Product p) {
		return ProductResponse.builder().
				id(p.getId()).
				name(p.getName()).
				description(p.getDescription()).
				price(p.getPrice()).build();
	}
	
	
	
}
