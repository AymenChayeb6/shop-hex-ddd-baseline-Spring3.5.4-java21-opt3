package com.example.shop.application.web;
import com.example.shop.application.core.order.*; import com.example.shop.application.web.dto.*; import com.example.shop.application.web.mapper.*; 
import com.example.shop.domain.order.model.*; import com.example.shop.domain.order.ports.*; 
import org.springframework.web.bind.annotation.*; import org.springframework.http.*; import io.swagger.v3.oas.annotations.tags.Tag; import jakarta.validation.Valid; import java.util.UUID; import java.math.BigDecimal;
@Tag(name="Orders") @RestController @RequestMapping("/api/orders")
public class OrderController {
  private final OrderUseCases usecases; private final WebOrderMapper mapper; private final OrderRepository repo;
  public OrderController(OrderUseCases u, WebOrderMapper m, OrderRepository r){ this.usecases=u; this.mapper=m; this.repo=r; }
  @PostMapping @ResponseStatus(HttpStatus.CREATED) public OrderResponse create(@RequestBody @Valid CreateOrderRequest req){ return mapper.toResponse(usecases.place(mapper.toCommand(req))); }
  @GetMapping("/{id}") public OrderResponse get(@PathVariable UUID id){ return mapper.toResponse(repo.findById(new OrderId(id)).orElseThrow(() -> new RuntimeException("not found"))); }
  @PostMapping("/{id}/pay") public OrderResponse pay(@PathVariable UUID id){ return mapper.toResponse(usecases.pay(new OrderId(id))); }
  @PostMapping("/{id}/cancel") public OrderResponse cancel(@PathVariable UUID id){ return mapper.toResponse(usecases.cancel(new OrderId(id))); }
  @PostMapping("/{id}/items") public OrderResponse add(@PathVariable UUID id, @RequestBody @Valid CreateOrderRequest.Item item){ return mapper.toResponse(usecases.addItem(new OrderId(id), item.productId(), item.quantity(), item.unitPrice())); }
  @DeleteMapping("/{id}/items/{productId}") public OrderResponse remove(@PathVariable UUID id, @PathVariable String productId){ return mapper.toResponse(usecases.removeItem(new OrderId(id), productId)); }
}
