package com.bayer.assessment.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

/**
 * KafkaTopicConfig is responsible for programmatically creating Kafka topics
 * required by the Order Stream Processor application.
 * <p>
 * Responsibilities:
 * - Create the "order-created" topic for new orders.
 * - Create the "valid-orders" topic for orders that pass validation.
 * - Create the "fraudulent-orders" topic for orders flagged as fraudulent.
 * - Set partitions, replication, and minimum in-sync replicas configuration for each topic.
 */
@Configuration
public class KafkaTopicConfig {

    private static final Logger LOGGER = LoggerFactory.getLogger(KafkaTopicConfig.class);

    /**
     * Creates the "order-created" Kafka topic.
     * <p>
     * Topic details:
     * - Partitions: 3
     * - Replicas: 1
     * - Minimum in-sync replicas: 1
     *
     * @return NewTopic instance for "order-created"
     */
    @Bean
    public NewTopic orderCreatedTopic() {
        LOGGER.info("Creating Kafka topic: 'order-created' with 3 partitions and 1 replica");
        return TopicBuilder.name("order-created")
                .partitions(3)
                .replicas(1)
                .config("min.insync.replicas", "1")
                .build();
    }

    /**
     * Creates the "valid-orders" Kafka topic.
     * <p>
     * Topic details:
     * - Partitions: 3
     * - Replicas: 1
     * - Minimum in-sync replicas: 1
     *
     * @return NewTopic instance for "valid-orders"
     */
    @Bean
    public NewTopic validOrdersTopic() {
        LOGGER.info("Creating Kafka topic: 'valid-orders' with 3 partitions and 1 replica");
        return TopicBuilder.name("valid-orders")
                .partitions(3)
                .replicas(1)
                .config("min.insync.replicas", "1")
                .build();
    }

    /**
     * Creates the "fraudulent-orders" Kafka topic.
     * <p>
     * Topic details:
     * - Partitions: 3
     * - Replicas: 1
     * - Minimum in-sync replicas: 1
     *
     * @return NewTopic instance for "fraudulent-orders"
     */
    @Bean
    public NewTopic fraudulentOrdersTopic() {
        LOGGER.info("Creating Kafka topic: 'fraudulent-orders' with 3 partitions and 1 replica");
        return TopicBuilder.name("fraudulent-orders")
                .partitions(3)
                .replicas(1)
                .config("min.insync.replicas", "1")
                .build();
    }


}