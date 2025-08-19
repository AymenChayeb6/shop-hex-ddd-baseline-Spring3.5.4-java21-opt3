package com.example.shop.application.web;
import com.example.shop.application.web.dto.*; import com.example.shop.domain.customer.model.*; import com.example.shop.domain.customer.ports.*; import com.example.shop.domain.common.Email;
import org.springframework.web.bind.annotation.*; import io.swagger.v3.oas.annotations.tags.Tag; import jakarta.validation.Valid;
@Tag(name="Customers") @RestController @RequestMapping("/api/customers")
public class CustomerController {
  private final CustomerRepository repo; public CustomerController(CustomerRepository r){ this.repo=r; }
  @PostMapping public CustomerDto register(@RequestBody @Valid CustomerDto dto){
    Customer c = new Customer(new CustomerId(java.util.UUID.randomUUID()), dto.fullName, new Email(dto.email));
    return new CustomerDto(c.id().value(), c.fullName(), c.email().value());
  }
  @GetMapping public CustomerDto byEmail(@RequestParam String email){
    Customer c = repo.findByEmail(email).orElseThrow(() -> new RuntimeException("not found"));
    return new CustomerDto(c.id().value(), c.fullName(), c.email().value());
  }
}
