
package com.shop.ecommerce.controller;

import com.shop.ecommerce.model.Product;
import com.shop.ecommerce.model.Category;
import com.shop.ecommerce.repository.ProductRepository;
import com.shop.ecommerce.repository.CategoryRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductController(
            ProductRepository productRepository,
            CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    // Get all products
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productRepository.findAll());
    }

    // Get product by ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {

        Product product = productRepository.findById(id).orElse(null);

        if (product == null) {
            return ResponseEntity.<Product>notFound().build();
        }

        return ResponseEntity.ok(product);
    }

    // Add product
    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {

        if (product.getCategory() != null &&
                product.getCategory().getId() != null) {

            Category category = categoryRepository
                    .findById(product.getCategory().getId())
                    .orElse(null);

            if (category == null) {
                return ResponseEntity.<Product>notFound().build();
            }

            product.setCategory(category);
        }

        Product savedProduct = productRepository.save(product);

        return ResponseEntity.ok(savedProduct);
    }

    // Update product
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable Long id,
            @RequestBody Product product) {

        Product existingProduct = productRepository.findById(id).orElse(null);

        if (existingProduct == null) {
            return ResponseEntity.<Product>notFound().build();
        }

        existingProduct.setName(product.getName());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setQuantity(product.getQuantity());

        if (product.getCategory() != null &&
                product.getCategory().getId() != null) {

            Category category = categoryRepository
                    .findById(product.getCategory().getId())
                    .orElse(null);

            if (category == null) {
                return ResponseEntity.<Product>notFound().build();
            }

            existingProduct.setCategory(category);
        }

        Product updatedProduct = productRepository.save(existingProduct);

        return ResponseEntity.ok(updatedProduct);
    }

    // Delete product
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {

        if (!productRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        productRepository.deleteById(id);

        return ResponseEntity.ok("Product deleted successfully");
    }
}
