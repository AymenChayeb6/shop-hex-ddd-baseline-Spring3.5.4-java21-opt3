package com.example.shop.domain.product.ports;
import com.example.shop.domain.product.model.*; import java.util.*;
public interface ProductRepository {
  Product save(Product p);
  Optional<Product> findById(ProductId id);
  Optional<Product> findByName(String name);
  List<Product> findAll();
  void deleteById(ProductId id);
  List<Product> search(String nameLike, java.math.BigDecimal minPrice, java.math.BigDecimal maxPrice, int page, int size, String sortBy, boolean asc);
  long countSearch(String nameLike, java.math.BigDecimal minPrice, java.math.BigDecimal maxPrice);
}
