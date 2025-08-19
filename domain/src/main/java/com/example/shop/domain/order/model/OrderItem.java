package com.example.shop.domain.order.model;
public final class OrderItem {
  private final String productId; private int quantity; private Money unitPrice;
  public OrderItem(String productId, int quantity, Money unitPrice){ if(quantity<=0) throw new IllegalArgumentException("qty>0"); this.productId=productId; this.quantity=quantity; this.unitPrice=unitPrice; }
  public String productId(){return productId;} public int quantity(){return quantity;} public Money unitPrice(){return unitPrice;}
  public Money lineTotal(){return unitPrice.times(quantity);} public void changeQuantity(int q){ if(q<=0) throw new IllegalArgumentException("qty>0"); this.quantity=q; }
}
