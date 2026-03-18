package com.example.skill8.controller;

import com.example.skill8.model.Product;
import com.example.skill8.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    // GET /products/category/{category} → fetch products by category
    @GetMapping("/category/{category}")
    public ResponseEntity<Map<String, Object>> getByCategory(@PathVariable String category) {
        Map<String, Object> response = new HashMap<>();

        List<Product> products = productRepository.findByCategoryJPQL(category);

        if (products.isEmpty()) {
            response.put("success", false);
            response.put("message", "No products found in category: " + category);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        response.put("success", true);
        response.put("message", "Products fetched for category: " + category);
        response.put("count", products.size());
        response.put("data", products);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    // GET /products/filter?min=100&max=500 → filter products by price range
    @GetMapping("/filter")
    public ResponseEntity<Map<String, Object>> filterByPrice(
            @RequestParam double min,
            @RequestParam double max) {
        Map<String, Object> response = new HashMap<>();

        if (min < 0 || max < 0 || min > max) {
            response.put("success", false);
            response.put("message", "Invalid price range: min=" + min + ", max=" + max);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        List<Product> products = productRepository.findByPriceBetween(min, max);

        if (products.isEmpty()) {
            response.put("success", false);
            response.put("message", "No products found in price range: " + min + " - " + max);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        response.put("success", true);
        response.put("message", "Products found in price range: " + min + " - " + max);
        response.put("count", products.size());
        response.put("data", products);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    // GET /products/sorted → return products sorted by price ascending
    @GetMapping("/sorted")
    public ResponseEntity<Map<String, Object>> getSortedByPrice() {
        Map<String, Object> response = new HashMap<>();

        List<Product> products = productRepository.findAllSortedByPriceAsc();

        if (products.isEmpty()) {
            response.put("success", false);
            response.put("message", "No products found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        response.put("success", true);
        response.put("message", "Products sorted by price (ascending)");
        response.put("count", products.size());
        response.put("data", products);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    // GET /products/expensive/{price} → return products above given price
    @GetMapping("/expensive/{price}")
    public ResponseEntity<Map<String, Object>> getExpensiveProducts(@PathVariable double price) {
        Map<String, Object> response = new HashMap<>();

        if (price < 0) {
            response.put("success", false);
            response.put("message", "Invalid price value: " + price);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        List<Product> products = productRepository.findProductsAbovePrice(price);

        if (products.isEmpty()) {
            response.put("success", false);
            response.put("message", "No products found above price: " + price);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        response.put("success", true);
        response.put("message", "Products above price: " + price);
        response.put("count", products.size());
        response.put("data", products);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    // GET /products → return all products
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllProducts() {
        Map<String, Object> response = new HashMap<>();

        List<Product> products = productRepository.findAll();

        if (products.isEmpty()) {
            response.put("success", false);
            response.put("message", "No products found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        response.put("success", true);
        response.put("message", "All products fetched successfully");
        response.put("count", products.size());
        response.put("data", products);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
