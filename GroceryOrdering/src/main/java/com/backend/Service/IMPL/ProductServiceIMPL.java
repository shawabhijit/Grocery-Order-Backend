package com.backend.Service.IMPL;

import com.backend.DTO.ProductRequest;
import com.backend.Entity.Product;
import com.backend.Repository.ProductRepo;
import com.backend.Service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceIMPL implements ProductService {

    private final ProductRepo productRepo;

    @Override
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    @Override
    public List<Product> getProductsByCategory(String category) {
        return productRepo.findByCategory(category);
    }

    @Override
    public Product getProductById(Long id) {
        return productRepo.findById(id).orElseThrow(
                () -> new RuntimeException("Product not found")
        );
    }

    @Override
    public Product createProduct(ProductRequest product) {
        Product newProduct = Product.builder()
                .name(product.getName())
                .price(product.getPrice())
                .category(product.getCategory())
                .quantity(product.getQuantity())
                .build();
        return productRepo.save(newProduct);
    }

    @Override
    public Product updateProduct(Long id, ProductRequest productDetails) {
        Product product = getProductById(id);
        product.setName(productDetails.getName());
        product.setPrice(productDetails.getPrice());
        product.setCategory(productDetails.getCategory());
        product.setQuantity(productDetails.getQuantity());
        return productRepo.save(product);
    }

    @Override
    public void deleteProduct(Long id) {
        if (productRepo.existsById(id)) {
            productRepo.deleteById(id);
        }
        else throw new RuntimeException("Product not found");
    }
}
