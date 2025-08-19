package com.example.shop.domain.order;
import com.example.shop.domain.order.model.*; import org.junit.jupiter.api.Test; import java.math.BigDecimal; import static org.assertj.core.api.Assertions.*;
class OrderTest {
  @Test void total_and_change_qty(){ Order o=new Order(OrderId.newId()); o.addItem(new OrderItem("P1",2,Money.of(new BigDecimal("10.00")))); o.changeQuantity("P1",3); assertThat(o.total().value()).isEqualByComparingTo("30.00"); }
  @Test void cancel_draft(){ Order o=new Order(OrderId.newId()); o.addItem(new OrderItem("P1",1,Money.of(new BigDecimal("5.00")))); o.cancel(); assertThat(o.status()).isEqualTo(OrderStatus.CANCELED); }
}
