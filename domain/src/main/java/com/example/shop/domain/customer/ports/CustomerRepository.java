package com.example.shop.domain.customer.ports;
import com.example.shop.domain.customer.model.*; import java.util.*;
public interface CustomerRepository {
  Customer save(Customer c);
  Optional<Customer> findById(CustomerId id);
  Optional<Customer> findByEmail(String email);
}
