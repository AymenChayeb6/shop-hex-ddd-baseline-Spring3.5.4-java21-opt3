package com.example.shop.application.web.mapper;
import com.example.shop.application.web.dto.*; import com.example.shop.application.core.order.*;
import com.example.shop.domain.order.model.*; public class WebOrderMapper {
  public PlaceOrderCommand toCommand(CreateOrderRequest req){
    java.util.List<PlaceOrderCommand.Item> items = new java.util.ArrayList<>();
    for(var i: req.items){ items.add(new PlaceOrderCommand.Item(i.productId, i.quantity, i.unitPrice)); }
    return new PlaceOrderCommand(items);
  }
  public OrderResponse toResponse(Order o){
    java.util.List<OrderResponse.Line> lines=new java.util.ArrayList<>();
    for(OrderItem it: o.items()){ lines.add(new OrderResponse.Line(it.productId(), it.quantity(), it.unitPrice().value(), it.lineTotal().value())); }
    OrderResponse r=new OrderResponse(); r.id=o.id().value(); r.status=o.status().name(); r.total=o.total().value(); r.items=lines; return r;
  }
}
