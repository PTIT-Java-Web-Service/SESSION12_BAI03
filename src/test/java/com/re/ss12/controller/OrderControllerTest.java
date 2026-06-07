package com.re.ss12.controller;

import com.re.ss12.model.Order;
import com.re.ss12.service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private OrderService orderService;

    @Test
    void getAllOrders_200() throws Exception {
        when(orderService.getAllOrders()).thenReturn(List.of(
                new Order(1L, "A", "Laptop", 1, 1500.0),
                new Order(2L, "B", "Mouse", 2, 30.0)
        ));
        mockMvc.perform(get("/api/orders"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void getOrderById_Found_200() throws Exception {
        when(orderService.getOrderById(1L)).thenReturn(new Order(1L, "A", "Laptop", 1, 1500.0));
        mockMvc.perform(get("/api/orders/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.customerName").value("A"));
    }

    @Test
    void getOrderById_NotFound_404() throws Exception {
        when(orderService.getOrderById(999L)).thenThrow(new RuntimeException("Not found"));
        mockMvc.perform(get("/api/orders/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void addOrder_201() throws Exception {
        Order input = new Order(null, "C", "Keyboard", 1, 50.0);
        Order saved = new Order(3L, "C", "Keyboard", 1, 50.0);
        when(orderService.addOrder(new Order(null, "C", "Keyboard", 1, 50.0))).thenReturn(saved);
        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"customerName\":\"C\",\"product\":\"Keyboard\",\"quantity\":1,\"totalAmount\":50.0}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(3));
    }
}
