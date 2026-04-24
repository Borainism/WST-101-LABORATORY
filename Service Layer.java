package com.ws101.yourlastname.ecommerceapi.service;

import com.ws101.yourlastname.ecommerceapi.model.Product;
import com.ws101.yourlastname.ecommerceapi.exception.ProductNotFoundException;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final List<Product> productList = new ArrayList<>();
    private Long idCounter = 1L;

    public ProductService() {
        // sample data (10 products)
        for (int i = 1; i <= 10; i++) {
            productList.add(new Product(
                    idCounter++,
                    "Product " + i,
                    "Description " + i,
                    100.0 * i,
                    "Category" + (i % 3),
                    10 * i,
                    null
            ));
        }
    }

    public List<Product> getAllProducts() {
        return productList;
    }

    public Product getProductById(Long id) {
        return productList.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));
    }

    public Product createProduct(Product product) {
        product.setId(idCounter++);
        productList.add(product);
        return product;
    }

    public Product updateProduct(Long id, Product updatedProduct) {
        Product existing = getProductById(id);

        existing.setName(updatedProduct.getName());
        existing.setDescription(updatedProduct.getDescription());
        existing.setPrice(updatedProduct.getPrice());
        existing.setCategory(updatedProduct.getCategory());
        existing.setStockQuantity(updatedProduct.getStockQuantity());
        existing.setImageUrl(updatedProduct.getImageUrl());

        return existing;
    }

    public Product patchProduct(Long id, Map<String, Object> updates) {
        Product product = getProductById(id);

        updates.forEach((key, value) -> {
            switch (key) {
                case "name" -> product.setName((String) value);
                case "description" -> product.setDescription((String) value);
                case "price" -> product.setPrice((Double) value);
                case "category" -> product.setCategory((String) value);
                case "stockQuantity" -> product.setStockQuantity((Integer) value);
                case "imageUrl" -> product.setImageUrl((String) value);
            }
        });

        return product;
    }

    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        productList.remove(product);
    }

    public List<Product> filterProducts(String filterType, String filterValue) {
        return switch (filterType.toLowerCase()) {
            case "category" -> productList.stream()
                    .filter(p -> p.getCategory().equalsIgnoreCase(filterValue))
                    .collect(Collectors.toList());

            case "name" -> productList.stream()
                    .filter(p -> p.getName().toLowerCase().contains(filterValue.toLowerCase()))
                    .collect(Collectors.toList());

            case "price" -> {
                double price = Double.parseDouble(filterValue);
                yield productList.stream()
                        .filter(p -> p.getPrice() == price)
                        .collect(Collectors.toList());
            }

            default -> new ArrayList<>();
        };
    }
}