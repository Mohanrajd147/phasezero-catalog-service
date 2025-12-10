package com.org.phasezero_catalog_service.service;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.org.phasezero_catalog_service.dto.ProductRequest;
import com.org.phasezero_catalog_service.dto.ProductResponse;
import com.org.phasezero_catalog_service.exception.ProductAlreadyExistsException;
import com.org.phasezero_catalog_service.model.Product;
import com.org.phasezero_catalog_service.repository.ProductRepository;


@Service
public class ProductServiceImpl implements ProductService{

	 private final ProductRepository productRepository;

	    public ProductServiceImpl(ProductRepository productRepository) {
	        this.productRepository = productRepository;
	    }
	    @Override
	    public ProductResponse addProduct(ProductRequest request) {
	    	productRepository.findByPartNumber(request.getPartNumber())
            .ifPresent(existing -> {
                throw new ProductAlreadyExistsException(
                        "Product with partNumber '" + request.getPartNumber() + "' already exists");
            });
	    	 if (request.getPrice() < 0) {
	             throw new IllegalArgumentException("price cannot be negative");
	         }

	         if (request.getStock() < 0) {
	             throw new IllegalArgumentException("stock cannot be negative");
	         }
	         String normalizedPartName = request.getPartName().toLowerCase(Locale.ROOT);

	         Product product = new Product();
	         product.setPartNumber(request.getPartNumber());
	         product.setPartName(normalizedPartName);
	         product.setCategory(request.getCategory());
	         product.setPrice(request.getPrice());
	         product.setStock(request.getStock());

	         Product saved = productRepository.save(product);

	         return mapToResponse(saved);
	     }
	    @Override
	    public List<ProductResponse> listAllProducts() {
	        return productRepository.findAll().stream()
	                .map(this::mapToResponse)
	                .collect(Collectors.toList());
	    }

	    @Override
	    public List<ProductResponse> searchByName(String text) {
	        String search = text.toLowerCase(Locale.ROOT);

	        return productRepository.findAll().stream()
	                .filter(p -> p.getPartName() != null && p.getPartName().contains(search))
	                .map(this::mapToResponse)
	                .collect(Collectors.toList());
	    }
	    @Override
	    public List<ProductResponse> filterByCategory(String category) {
	        return productRepository.findAll().stream()
	                .filter(p -> p.getCategory() != null && p.getCategory().equalsIgnoreCase(category))
	                .map(this::mapToResponse)
	                .collect(Collectors.toList());
	    }

	    @Override
	    public List<ProductResponse> sortByPriceAscending() {
	        return productRepository.findAll().stream()
	                .sorted(Comparator.comparingDouble(Product::getPrice))
	                .map(this::mapToResponse)
	                .collect(Collectors.toList());
	    }
	    @Override
	    public double calculateTotalInventoryValue() {
	        return productRepository.findAll().stream()
	                .mapToDouble(p -> p.getPrice() * p.getStock())
	                .sum();
	    }

	    private ProductResponse mapToResponse(Product product) {
	        return new ProductResponse(
	                product.getId(),
	                product.getPartNumber(),
	                product.getPartName(),
	                product.getCategory(),
	                product.getPrice(),
	                product.getStock()
	        );
	    }
}
