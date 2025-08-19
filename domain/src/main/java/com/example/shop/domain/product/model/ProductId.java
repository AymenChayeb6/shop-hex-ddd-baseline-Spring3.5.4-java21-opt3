package com.example.shop.domain.product.model;
import java.util.UUID;
public record ProductId(UUID value){ public ProductId { if(value==null) throw new IllegalArgumentException(); } }
