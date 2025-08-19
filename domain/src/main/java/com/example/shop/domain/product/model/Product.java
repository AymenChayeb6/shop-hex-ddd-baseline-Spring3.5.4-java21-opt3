package com.example.shop.domain.product.model;
import com.example.shop.domain.order.model.Money; import java.util.Objects;
public class Product {
  private final ProductId id; private String name; private Money price;
  public Product(ProductId id, String name, Money price){ this.id=Objects.requireNonNull(id); setName(name); setPrice(price); }
  public ProductId id(){return id;} public String name(){return name;} public Money price(){return price;}
  public void setName(String n){ if(n==null || n.isBlank()) throw new IllegalArgumentException("name"); this.name=n; }
  public void setPrice(Money p){ if(p==null) throw new IllegalArgumentException("price"); this.price=p; }
}
