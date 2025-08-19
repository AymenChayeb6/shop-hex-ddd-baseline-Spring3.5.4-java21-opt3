package com.example.shop.domain.common;
public record Email(String value) {
  public Email {
    if (value == null || !value.contains("@")) throw new IllegalArgumentException("Invalid email");
  }
}
