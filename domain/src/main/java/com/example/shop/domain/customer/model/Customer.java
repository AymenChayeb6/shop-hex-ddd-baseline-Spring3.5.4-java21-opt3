package com.example.shop.domain.customer.model;
import com.example.shop.domain.common.Email; import java.util.Objects;
public class Customer {
  private final CustomerId id; private String fullName; private Email email;
  public Customer(CustomerId id, String fullName, Email email){ this.id=Objects.requireNonNull(id); setFullName(fullName); setEmail(email); }
  public CustomerId id(){return id;} public String fullName(){return fullName;} public Email email(){return email;}
  public void setFullName(String n){ if(n==null || n.isBlank()) throw new IllegalArgumentException("name"); this.fullName=n; }
  public void setEmail(Email e){ this.email=Objects.requireNonNull(e); }
}
