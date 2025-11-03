package com.example.graphql.service;

import com.example.graphql.entity.Order;
import com.example.graphql.entity.User;
import com.example.graphql.repo.OrderRepository;
import com.example.graphql.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Order getOrderById(UUID id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<Order> getOrdersByUserId(UUID userId) {
        return orderRepository.findByUserId(userId);
    }

    @Transactional
    public Order createOrder(String name, Double price, UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        Order order = Order.builder()
                .name(name)
                .price(price)
                .user(user)
                .build();

        return orderRepository.save(order);
    }

    @Transactional
    public Order updateOrder(UUID id, String name, Double price, UUID userId) {
        Order order = getOrderById(id);

        if (name != null) {
            order.setName(name);
        }
        if (price != null) {
            order.setPrice(price);
        }
        if (userId != null) {
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
            order.setUser(user);
        }

        return orderRepository.save(order);
    }

    @Transactional
    public void deleteOrder(UUID id) {
        if (!orderRepository.existsById(id)) {
            throw new RuntimeException("Order not found with id: " + id);
        }
        orderRepository.deleteById(id);
    }
}