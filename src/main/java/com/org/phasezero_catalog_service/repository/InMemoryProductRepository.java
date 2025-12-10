package com.org.phasezero_catalog_service.repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

import com.org.phasezero_catalog_service.model.Product;

@Repository
public class InMemoryProductRepository implements ProductRepository{

	private final Map<String, Product> storage = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);
    
    @Override
    public synchronized Product save(Product product) {
        if (product.getId() == null) {
            product.setId(idGenerator.getAndIncrement());
        }
        storage.put(product.getPartNumber(), product);
        return product;
    }
    public List<Product> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Optional<Product> findByPartNumber(String partNumber) {
        return Optional.ofNullable(storage.get(partNumber));
    }
}
