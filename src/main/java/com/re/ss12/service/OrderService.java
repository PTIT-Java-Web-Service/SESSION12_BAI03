package com.re.ss12.service;

import com.re.ss12.model.Order;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderService {
    private final List<Order> orders = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public OrderService() {
        orders.add(new Order(idCounter.getAndIncrement(), "Nguyen Van A", "Laptop", 1, 1500.0));
        orders.add(new Order(idCounter.getAndIncrement(), "Tran Thi B", "Mouse", 2, 30.0));
    }

    public List<Order> getAllOrders() {
        return orders;
    }

    public Order getOrderById(Long id) {
        return orders.stream()
                .filter(o -> o.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    }

    public Order addOrder(Order order) {
        order.setId(idCounter.getAndIncrement());
        orders.add(order);
        return order;
    }

    public Order updateOrder(Long id, Order updated) {
        Order existing = getOrderById(id);
        existing.setCustomerName(updated.getCustomerName());
        existing.setProduct(updated.getProduct());
        existing.setQuantity(updated.getQuantity());
        existing.setTotalAmount(updated.getTotalAmount());
        return existing;
    }

    public void deleteOrder(Long id) {
        Order order = getOrderById(id);
        orders.remove(order);
    }
}
