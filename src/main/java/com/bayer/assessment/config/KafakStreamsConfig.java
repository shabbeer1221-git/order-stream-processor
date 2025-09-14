package com.bayer.assessment.config;

import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.StreamsConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafkaStreams;
import org.springframework.kafka.config.KafkaStreamsConfiguration;
import org.springframework.kafka.support.serializer.JsonSerde;

import java.util.HashMap;
import java.util.Map;

/**
 * KafkaStreamsConfig configures Kafka Streams for the application.
 *
 * Responsibilities:
 * - Enable Kafka Streams via @EnableKafkaStreams.
 * - Provide a KafkaStreamsConfiguration bean with essential properties.
 * - Define key and value Serdes for the stream processing.
 * - Set up the application ID and Kafka bootstrap servers.
 */
@Configuration
@EnableKafkaStreams
public class KafakStreamsConfig {

    /**
     * Creates the default KafkaStreamsConfiguration bean.
     *
     * Configuration properties:
     * - application.id: Unique identifier for this Kafka Streams application
     * - bootstrap.servers: Kafka broker addresses
     * - default key serde: String serializer/deserializer
     * - default value serde: JSON serializer/deserializer for Order objects
     *
     * @return KafkaStreamsConfiguration bean used by Spring Kafka Streams
     */
    @Bean(name = "defaultKafkaStreamsConfig")
    public KafkaStreamsConfiguration kafkaStreamsConfiguration() {
        Map<String, Object> props = new HashMap<>();

        props.put(StreamsConfig.APPLICATION_ID_CONFIG, "order-stream-processor");
        props.put(StreamsConfig.BOOTSTRAP_SERVERS_CONFIG, "kafka:9092");
        props.put(StreamsConfig.DEFAULT_KEY_SERDE_CLASS_CONFIG, Serdes.String().getClass().getName());
        props.put(StreamsConfig.DEFAULT_VALUE_SERDE_CLASS_CONFIG, JsonSerde.class);

        return new KafkaStreamsConfiguration(props);
    }

}
