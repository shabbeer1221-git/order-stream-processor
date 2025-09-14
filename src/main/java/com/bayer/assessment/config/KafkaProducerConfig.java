package com.bayer.assessment.config;

import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.support.serializer.JsonSerializer;

import java.util.HashMap;
import java.util.Map;

/**
 * KafkaProducerConfig configures the Kafka producer for the application.
 * <p>
 * Responsibilities:
 * - Define producer properties such as bootstrap servers and serializers.
 * - Create a ProducerFactory for producing messages to Kafka.
 * - Create a KafkaTemplate for sending messages to Kafka topics.
 * - Ensure proper JSON serialization for message values.
 */
@Configuration
public class KafkaProducerConfig {

    private static final Logger LOGGER = LoggerFactory.getLogger(KafkaProducerConfig.class);

    /**
     * Provides the configuration properties for the Kafka producer.
     * <p>
     * Properties set:
     * - bootstrap.servers: Kafka broker address
     * - key.serializer: String serializer for keys
     * - value.serializer: JSON serializer for values
     *
     * @return Map<String, Object> containing producer configuration
     */
    @Bean
    public Map<String, Object> producerConfig() {
        LOGGER.info("Setting up Kafka producer configuration");
        Map<String, Object> config = new HashMap<>();

        config.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "kafka:9092");
        config.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        config.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);
        LOGGER.debug("Kafka producer config: {}", config);
        return config;
    }

    /**
     * Creates a ProducerFactory that generates Kafka producers with the provided configuration.
     *
     * @return ProducerFactory<String, Object> for producing Kafka messages
     */
    @Bean
    public ProducerFactory<String, Object> producerFactory() {
        LOGGER.info("Creating Kafka ProducerFactory");
        return new DefaultKafkaProducerFactory<>(producerConfig());
    }

    /**
     * Creates a KafkaTemplate that provides high-level methods to send messages to Kafka topics.
     *
     * @return KafkaTemplate<String, Object> for sending messages
     */
    @Bean
    public KafkaTemplate<String, Object> kafkaTemplate() {
        LOGGER.info("Creating KafkaTemplate bean for sending messages");
        return new KafkaTemplate<>(producerFactory());
    }
}
