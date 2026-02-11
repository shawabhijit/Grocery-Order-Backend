package com.backend.Service;

import com.backend.DTO.ProductRequest;
import com.backend.Entity.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    List<Product> getProductsByCategory(String category);
    Product getProductById(Long id);
    Product createProduct(ProductRequest product);
    Product updateProduct(Long id, ProductRequest productDetails);
    void deleteProduct(Long id);
}
