package org.example.service;



import org.example.config.RabbitMQConfig;
import org.example.models.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQProducer {

    private static final Logger LOGGER = LoggerFactory.getLogger(RabbitMQProducer.class);
    private final RabbitTemplate rabbitTemplate;

    public RabbitMQProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendOrderToProcess(Order order) {
        LOGGER.info("Sending message to RabbitMQ: {}", order);
        // Directamente a la cola (sin exchange explícito para este ejemplo simple)
        rabbitTemplate.convertAndSend(RabbitMQConfig.QUEUE_ORDER_PROCESSING, order);
    }
}

