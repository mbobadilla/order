package org.example.config;



import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String QUEUE_ORDER_PROCESSING = "order_processing_queue";

    @Bean
    public Queue orderProcessingQueue() {
        return new Queue(QUEUE_ORDER_PROCESSING, true); // durable = true
    }

    // Configura el convertidor de mensajes para que los objetos Java se serialicen/deserialicen a JSON
    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
