package com.bayer.assessment.processor;

import com.bayer.assessment.model.Order;
import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.StreamsBuilder;
import org.apache.kafka.streams.kstream.Consumed;
import org.apache.kafka.streams.kstream.KStream;
import org.apache.kafka.streams.kstream.Produced;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.support.serializer.JsonSerde;

/**
 * OrderStreamProcessor is a Spring configuration class that defines
 * Kafka Streams topologies for processing orders.
 * <p>
 * Responsibilities:
 * - Consume orders from the "order-created" Kafka topic.
 * - Transform order data (uppercase product names, calculate total price).
 * - Apply simple fraud detection logic (flag orders with quantity > 10).
 * - Route orders to separate Kafka topics: "fraudulent-orders" and "valid-orders".
 * - Log key events during stream processing for monitoring and debugging.
 */
@Configuration
public class FraudDetectionStreamProcessor {

    private static final Logger LOGGER = LoggerFactory.getLogger(FraudDetectionStreamProcessor.class);

    /**
     * Defines a Kafka Streams bean that processes orders and detects fraudulent activity.
     * <p>
     * Steps:
     * 1. Reads orders from the 'order-created' Kafka topic.
     * 2. Transforms each order: uppercase product name and calculate total price.
     * 3. Branches orders into fraudulent (quantity > 10) and valid streams.
     * 4. Writes each branch to separate Kafka topics.
     * 5. Logs key events at INFO, DEBUG, and WARN levels.
     *
     * @param builder StreamsBuilder instance used to create Kafka Streams topology
     * @return KStream<String, Order> representing the transformed order stream
     */
    @Bean
    public KStream<String, Order> fraudDetectionStream(StreamsBuilder builder) {

        KStream<String, Order> orders = builder.stream(
                "order-created",
                Consumed.with(Serdes.String(), new JsonSerde<>(Order.class))
        );
        LOGGER.info("Subscribed to 'order-created' topic");

        KStream<String, Order> transformedOrders = orders.mapValues(order -> {
            order.setProduct(order.getProduct().toUpperCase());
            order.setPrice(order.getPrice() * order.getQuantity());
            LOGGER.debug("Transformed order: key={}, order={}", order.getOrderId(), order);
            return order;
        });

        KStream<String, Order>[] branches = transformedOrders.branch(
                (key, order) -> {
                    boolean isFraud = order.getQuantity() > 10;
                    if (isFraud) {
                        LOGGER.warn("Fraudulent order detected: key={}, order={}", key, order);
                    }
                    return isFraud;  // fraudulent
                },
                (key, order) -> {
                    LOGGER.info("Valid order: key={}, order={}", key, order);
                    return true;     // valid
                }
        );

        branches[0].to("fraudulent-orders", Produced.with(Serdes.String(), new JsonSerde<>(Order.class)));
        branches[1].to("valid-orders", Produced.with(Serdes.String(), new JsonSerde<>(Order.class)));
        LOGGER.info("Orders routed: fraudulent-orders -> {}, valid-orders -> {}", "fraudulent-orders", "valid-orders");
        return transformedOrders;
    }
}
