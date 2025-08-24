package org.example.consumer;



import org.example.config.RabbitMQConfig;
import org.example.models.Order;
import org.example.repository.OrderRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class RabbitMQConsumer {

    private static final Logger LOGGER = LoggerFactory.getLogger(RabbitMQConsumer.class);
    private final OrderRepository orderRepository;

    public RabbitMQConsumer(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @RabbitListener(queues = {RabbitMQConfig.QUEUE_ORDER_PROCESSING})
    public void receiveOrderForProcessing(Order order) {
        LOGGER.info("Received message from RabbitMQ: {}", order);
        // Simula un procesamiento de larga duración
        try {
            LOGGER.info("Processing order ID: {}", order.getId());
            Thread.sleep(2000); // Simula trabajo
            order.setStatus("COMPLETED");
            orderRepository.save(order);
            LOGGER.info("Order ID: {} processed and status updated to COMPLETED.", order.getId());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            LOGGER.error("Order processing interrupted for ID: {}", order.getId(), e);
            order.setStatus("FAILED");
            orderRepository.save(order);
        } catch (Exception e) {
            LOGGER.error("Error processing order ID: {}", order.getId(), e);
            order.setStatus("FAILED");
            orderRepository.save(order);
        }
    }
}
