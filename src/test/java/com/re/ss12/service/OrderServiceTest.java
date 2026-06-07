package com.re.ss12.service;

import com.re.ss12.model.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    private final OrderService orderService = new OrderService();

    @Test
    void getAllOrders_ReturnNonEmptyList() {
        assertNotNull(orderService.getAllOrders());
        assertFalse(orderService.getAllOrders().isEmpty());
    }

    @Test
    void getOrderById_Found() {
        Order order = orderService.getOrderById(1L);
        assertNotNull(order);
        assertEquals(1L, order.getId());
    }

    @Test
    void getOrderById_NotFound_ThrowException() {
        assertThrows(RuntimeException.class, () -> orderService.getOrderById(999L));
    }

    @Test
    void addOrder_Success() {
        Order newOrder = new Order(null, "Le Van C", "Keyboard", 1, 50.0);
        Order saved = orderService.addOrder(newOrder);
        assertNotNull(saved.getId());
        assertTrue(saved.getId() > 0);
    }

    @Test
    void updateOrder_Success() {
        Order updated = new Order(null, "Updated Name", "Updated Product", 5, 200.0);
        Order result = orderService.updateOrder(1L, updated);
        assertEquals("Updated Name", result.getCustomerName());
        assertEquals("Updated Product", result.getProduct());
    }

    @Test
    void deleteOrder_RemovesElement() {
        int sizeBefore = orderService.getAllOrders().size();
        orderService.deleteOrder(2L);
        assertEquals(sizeBefore - 1, orderService.getAllOrders().size());
    }
}
