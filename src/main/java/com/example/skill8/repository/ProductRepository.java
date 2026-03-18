package com.example.skill8.repository;

import com.example.skill8.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Derived query: fetch products by category
    List<Product> findByCategory(String category);

    // Derived query: fetch products within a price range
    List<Product> findByPriceBetween(double min, double max);

    // JPQL: fetch all products sorted by price ascending
    @Query("SELECT p FROM Product p ORDER BY p.price ASC")
    List<Product> findAllSortedByPriceAsc();

    // JPQL: fetch products above a given price
    @Query("SELECT p FROM Product p WHERE p.price > :price ORDER BY p.price ASC")
    List<Product> findProductsAbovePrice(@Param("price") double price);

    // JPQL: fetch products by category (case-insensitive)
    @Query("SELECT p FROM Product p WHERE LOWER(p.category) = LOWER(:category)")
    List<Product> findByCategoryJPQL(@Param("category") String category);
}
