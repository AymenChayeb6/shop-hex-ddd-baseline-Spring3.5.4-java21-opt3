package com.example.shop.domain.order.model;
import java.math.BigDecimal; import java.math.RoundingMode; import java.util.Objects;
public final class Money {
  private final BigDecimal amount;
  public static Money zero(){ return new Money(BigDecimal.ZERO); }
  public static Money of(BigDecimal v){ return new Money(v); }
  private Money(BigDecimal a){ Objects.requireNonNull(a); this.amount = a.setScale(2, RoundingMode.HALF_UP); if(this.amount.signum()<0) throw new IllegalArgumentException("negative"); }
  public BigDecimal value(){ return amount; }
  public Money plus(Money o){ return new Money(amount.add(o.amount)); }
  public Money times(int q){ return new Money(amount.multiply(BigDecimal.valueOf(q))); }
}
