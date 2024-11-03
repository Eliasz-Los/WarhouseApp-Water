package be.kdg.water.messages.config;

import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQTopology {
    public static final String WATER_EXCHANGE = "water-exchange";

    @Bean
    TopicExchange demoExchange() {
        return new TopicExchange(WATER_EXCHANGE);
    }
}
