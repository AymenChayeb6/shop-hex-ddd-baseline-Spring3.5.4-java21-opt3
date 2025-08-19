package com.example.shop.domain.customer.model;
import java.util.UUID;
public record CustomerId(UUID value){ public CustomerId { if(value==null) throw new IllegalArgumentException(); } }
