package microservices.event_store_order_service.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic orderCreatedTopic() {
        return TopicBuilder.name("order-created-events")
                .partitions(3) // Multiple partitions allow us to scale consumers later
                .replicas(1)   // Just 1 replica needed for our local Docker broker
                .build();
    }
}
