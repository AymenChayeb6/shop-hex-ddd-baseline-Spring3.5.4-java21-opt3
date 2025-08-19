package com.example.shop.application.web;
import com.example.shop.application.core.product.*; import com.example.shop.domain.product.ports.*; import com.example.shop.domain.product.model.*; import com.example.shop.domain.order.model.Money;
import org.junit.jupiter.api.Test; import org.springframework.beans.factory.annotation.Autowired; import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest; import org.springframework.boot.test.mock.mockito.MockBean; import org.springframework.http.MediaType; import org.springframework.test.web.servlet.MockMvc; import java.math.BigDecimal; import java.util.*; import static org.mockito.Mockito.*; import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*; import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@WebMvcTest(controllers=ProductController.class)
class ProductControllerWebMvcTest {
  @Autowired MockMvc mvc; @MockBean CreateOrUpdateProductUseCase upsert; @MockBean ProductRepository repo;
  @Test void create() throws Exception {
    var id = java.util.UUID.randomUUID();
    var p = new com.example.shop.domain.product.model.Product(new ProductId(id), "Mouse", Money.of(new BigDecimal("19.90")));
    when(upsert.handle(any())).thenReturn(p);
    mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON).content("{"name":"Mouse","price":19.90}"))
      .andExpect(status().isOk())
      .andExpect(jsonPath("$.id").value(id.toString()))
      .andExpect(jsonPath("$.name").value("Mouse"));
  }
}
