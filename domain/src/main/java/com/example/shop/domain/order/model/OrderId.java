package com.example.shop.domain.order.model;
import java.util.*; public final class OrderId { private final UUID value; public OrderId(UUID v){ this.value=Objects.requireNonNull(v);} public static OrderId newId(){ return new OrderId(UUID.randomUUID()); } public UUID value(){ return value; } }
