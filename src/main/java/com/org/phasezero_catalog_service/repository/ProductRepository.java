package com.org.phasezero_catalog_service.repository;

import java.util.List;
import java.util.Optional;

import com.org.phasezero_catalog_service.model.Product;


public interface ProductRepository {

	 Product save(Product product);

	    List<Product> findAll();

	    Optional<Product> findByPartNumber(String partNumber);
}
