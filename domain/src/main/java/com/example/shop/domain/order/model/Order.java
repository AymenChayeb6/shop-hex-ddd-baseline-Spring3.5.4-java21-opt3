package com.example.shop.domain.order.model;
import java.util.*; public class Order {
  private final OrderId id; private final java.util.List<OrderItem> items=new ArrayList<>(); private OrderStatus status=OrderStatus.DRAFT;
  public Order(OrderId id){ this.id=id; } public OrderId id(){return id;} public OrderStatus status(){return status;} public java.util.List<OrderItem> items(){ return java.util.Collections.unmodifiableList(items); }
  public void addItem(OrderItem i){ ensureDraft(); items.add(i); }
  public void removeItem(String productId){ ensureDraft(); items.removeIf(x -> x.productId().equals(productId)); }
  public void changeQuantity(String productId, int q){ ensureDraft(); items.stream().filter(i->i.productId().equals(productId)).findFirst().orElseThrow(()->new DomainException("not found")).changeQuantity(q); }
  public Money total(){ return items.stream().map(OrderItem::lineTotal).reduce(Money.zero(), Money::plus); }
  public void place(){ ensureDraft(); if(items.isEmpty()) throw new DomainException("empty order"); status=OrderStatus.PLACED; }
  public void cancel(){ if(status==OrderStatus.PAID) throw new DomainException("already paid"); status=OrderStatus.CANCELED; }
  public void markPaid(){ if(status!=OrderStatus.PLACED) throw new DomainException("not placed"); status=OrderStatus.PAID; }
  private void ensureDraft(){ if(status!=OrderStatus.DRAFT) throw new DomainException("not draft"); }
}
