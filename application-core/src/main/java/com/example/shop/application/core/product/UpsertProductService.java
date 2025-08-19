package com.example.shop.application.core.product;
import com.example.shop.domain.product.model.*; import com.example.shop.domain.order.model.Money; import com.example.shop.domain.product.ports.ProductRepository;
public class UpsertProductService implements CreateOrUpdateProductUseCase {
  private final ProductRepository repo; public UpsertProductService(ProductRepository r){ this.repo=r; }
  public Product handle(UpsertProductCommand cmd){
    ProductId id = new ProductId(java.util.Optional.ofNullable(cmd.id()).orElse(java.util.UUID.randomUUID()));
    return repo.save(new Product(id, cmd.name(), Money.of(cmd.price())));
  }
}
