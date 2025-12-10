package com.org.phasezero_catalog_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import com.org.phasezero_catalog_service.dto.ProductRequest;
import com.org.phasezero_catalog_service.dto.ProductResponse;
import com.org.phasezero_catalog_service.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/products")
public class ProductController {

	private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse addProduct(@Valid @RequestBody ProductRequest request) {
        return productService.addProduct(request);
    }
    @GetMapping
    public List<ProductResponse> listAllProducts() {
        return productService.listAllProducts();
    }
    @GetMapping("/search")
    public List<ProductResponse> searchByName(@RequestParam("name") String name) {
        return productService.searchByName(name);
    }
    @GetMapping("/filter")
    public List<ProductResponse> filterByCategory(@RequestParam("category") String category) {
        return productService.filterByCategory(category);
    }
    @GetMapping("/sort/by-price")
    public List<ProductResponse> sortByPriceAscending() {
        return productService.sortByPriceAscending();
    }
    @GetMapping("/inventory/value")
    public double getInventoryValue() {
        return productService.calculateTotalInventoryValue();
    }
}











