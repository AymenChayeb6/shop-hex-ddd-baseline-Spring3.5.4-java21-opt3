package com.example.shop.application.core.order;
import com.example.shop.domain.order.model.*; import com.example.shop.domain.order.ports.*; 
public class OrderService implements OrderUseCases {
  private final OrderRepository orders; private final PaymentPort payment;
  public OrderService(OrderRepository o, PaymentPort p){ this.orders=o; this.payment=p; }
  public Order place(PlaceOrderCommand cmd){
    Order o=new Order(OrderId.newId());
    for(var it: cmd.items()){ o.addItem(new OrderItem(it.productId(), it.quantity(), Money.of(it.unitPrice()))); }
    o.place(); return orders.save(o);
  }
  public Order pay(OrderId id){
    Order o = orders.findById(id).orElseThrow(() -> new RuntimeException("order not found"));
    if(!payment.authorize(o.id(), o.total())) throw new DomainException("payment failed");
    o.markPaid(); return orders.save(o);
  }
  public Order cancel(OrderId id){
    Order o = orders.findById(id).orElseThrow(() -> new RuntimeException("order not found"));
    o.cancel(); return orders.save(o);
  }
  public Order addItem(OrderId id, String productId, int qty, java.math.BigDecimal unitPrice){
    Order o = orders.findById(id).orElseThrow(() -> new RuntimeException("order not found"));
    o.addItem(new OrderItem(productId, qty, Money.of(unitPrice))); return orders.save(o);
  }
  public Order removeItem(OrderId id, String productId){
    Order o = orders.findById(id).orElseThrow(() -> new RuntimeException("order not found"));
    o.removeItem(productId); return orders.save(o);
  }
}
