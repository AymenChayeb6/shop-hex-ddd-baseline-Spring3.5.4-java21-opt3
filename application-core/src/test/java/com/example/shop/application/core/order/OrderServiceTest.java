package com.example.shop.application.core.order;
import com.example.shop.domain.order.model.*; import com.example.shop.domain.order.ports.*; import org.junit.jupiter.api.Test; import static org.mockito.Mockito.*; import static org.assertj.core.api.Assertions.*; import java.math.BigDecimal;
class OrderServiceTest {
  @Test void place_then_pay(){
    OrderRepository repo=mock(OrderRepository.class); when(repo.save(any())).thenAnswer(inv->inv.getArgument(0));
    PaymentPort pay=mock(PaymentPort.class); when(pay.authorize(any(), any())).thenReturn(true);
    OrderService svc=new OrderService(repo, pay);
    var cmd=new PlaceOrderCommand(java.util.List.of(new PlaceOrderCommand.Item("SKU",1,new BigDecimal("3.00"))));
    Order placed=svc.place(cmd); assertThat(placed.status()).isEqualTo(OrderStatus.PLACED);
  }
}
