package com.org.phasezero_catalog_service.service;


import java.util.*;

import com.org.phasezero_catalog_service.dto.ProductRequest;
import com.org.phasezero_catalog_service.dto.ProductResponse;
public interface ProductService {

	 ProductResponse addProduct(ProductRequest request);

	    List<ProductResponse> listAllProducts();

	    List<ProductResponse> searchByName(String text);

	    List<ProductResponse> filterByCategory(String category);

	    List<ProductResponse> sortByPriceAscending();

	    double calculateTotalInventoryValue();
}
