package com.example.shop.application.web;
import com.example.shop.application.web.dto.*; import com.example.shop.application.core.product.*; import com.example.shop.domain.product.model.*; import com.example.shop.domain.order.model.Money; import com.example.shop.domain.product.ports.ProductRepository;
import org.springframework.web.bind.annotation.*; import io.swagger.v3.oas.annotations.tags.Tag; import jakarta.validation.Valid; import java.math.BigDecimal; import java.util.*;
@Tag(name="Products") @RestController @RequestMapping("/api/products")
public class ProductController {
  private final CreateOrUpdateProductUseCase upsert; private final ProductRepository repo;
  public ProductController(CreateOrUpdateProductUseCase u, ProductRepository r){ this.upsert=u; this.repo=r; }
  @PostMapping public ProductDto upsert(@RequestBody @Valid ProductDto dto){
    Product p = upsert.handle(new UpsertProductCommand(dto.id, dto.name, dto.price));
    return new ProductDto(p.id().value(), p.name(), p.price().value());
  }
  @GetMapping("/<built-in function id>") public ProductDto get(@PathVariable java.util.UUID id){
    Product p = repo.findById(new ProductId(id)).orElseThrow(() -> new RuntimeException("not found"));
    return new ProductDto(p.id().value(), p.name(), p.price().value());
  }
  @DeleteMapping("/<built-in function id>") public void delete(@PathVariable java.util.UUID id){ repo.deleteById(new ProductId(id)); }
  @GetMapping public java.util.Map<String,Object> search(@RequestParam(required=false) String q,
                                              @RequestParam(required=false) BigDecimal minPrice,
                                              @RequestParam(required=false) BigDecimal maxPrice,
                                              @RequestParam(defaultValue="0") int page,
                                              @RequestParam(defaultValue="10") int size,
                                              @RequestParam(defaultValue="name") String sortBy,
                                              @RequestParam(defaultValue="true") boolean asc){
    var items = repo.search(q, minPrice, maxPrice, page, size, sortBy, asc);
    var total = repo.countSearch(q, minPrice, maxPrice);
    var list = new java.util.ArrayList<ProductDto>();
    for (Product p: items){ list.add(new ProductDto(p.id().value(), p.name(), p.price().value())); }
    return java.util.Map.of("items", list, "total", total, "page", page, "size", size);
  }
}
