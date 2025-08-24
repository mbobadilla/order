package org.example.service;



import org.example.models.Order;
import org.example.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final RabbitMQProducer rabbitMQProducer;

    public OrderService(OrderRepository orderRepository, RabbitMQProducer rabbitMQProducer) {
        this.orderRepository = orderRepository;
        this.rabbitMQProducer = rabbitMQProducer;
    }

    public Order createOrder(Order order) {
        Order savedOrder = orderRepository.save(order); // Guarda inicialmente con estado PENDING
        rabbitMQProducer.sendOrderToProcess(savedOrder); // Envía a la cola para procesamiento asíncrono
        return savedOrder;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id).orElse(null);
    }
}

