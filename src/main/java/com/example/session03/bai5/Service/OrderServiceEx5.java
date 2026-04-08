package com.example.session03.bai5.Service;

import com.example.session03.bai5.Repository.OrderRepositoryEx5;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceEx5 {

    private final OrderRepositoryEx5 orderRepository;

    @Autowired
    public OrderServiceEx5(OrderRepositoryEx5 orderRepository) {
        this.orderRepository = orderRepository;
    }

    public String getAllOrders() {
        return orderRepository.getAllOrders();
    }

    public String getOrderById(Long id) {
        return orderRepository.getOrderById(id);
    }

    public String createOrder() {
        return orderRepository.createOrder();
    }

    public String cancelOrder(Long id) {
        return orderRepository.cancelOrder(id);
    }
}