package com.example.skill8;

import com.example.skill8.model.Product;
import com.example.skill8.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Skill8Application {

    public static void main(String[] args) {
        SpringApplication.run(Skill8Application.class, args);
    }

    @Bean
    public CommandLineRunner loadData(ProductRepository productRepository) {
        return args -> {
            productRepository.save(new Product(null, "Laptop",        "Electronics", 75000.00));
            productRepository.save(new Product(null, "Smartphone",    "Electronics", 45000.00));
            productRepository.save(new Product(null, "Headphones",    "Electronics",  3500.00));
            productRepository.save(new Product(null, "Office Chair",  "Furniture",   12000.00));
            productRepository.save(new Product(null, "Study Table",   "Furniture",    8500.00));
            productRepository.save(new Product(null, "Java Book",     "Books",          799.00));
            productRepository.save(new Product(null, "Spring Book",   "Books",          999.00));
            productRepository.save(new Product(null, "Running Shoes", "Sports",        4500.00));
            productRepository.save(new Product(null, "Yoga Mat",      "Sports",         850.00));
            productRepository.save(new Product(null, "Backpack",      "Accessories",   2200.00));

            System.out.println("✅ Sample products loaded successfully!");
        };
    }
}
