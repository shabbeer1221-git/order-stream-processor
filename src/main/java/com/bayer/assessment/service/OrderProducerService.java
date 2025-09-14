package com.bayer.assessment.service;

import com.bayer.assessment.model.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

/**
 * OrderProducerService is responsible for sending Order objects to Kafka topics.
 * <p>
 * Responsibilities:
 * - Publish orders to the "order-created" Kafka topic.
 * - Log successful order creation with partition and offset details.
 * - Log any failures during order publishing.
 * - Supports asynchronous sending using CompletableFuture.
 */
@Service
public class OrderProducerService {

    private static final Logger LOGGER = LoggerFactory.getLogger(OrderProducerService.class);


    private final KafkaTemplate<String, Object> kafkaTemplate;

    /**
     * Constructor-based dependency injection for KafkaTemplate.
     *
     * @param kafkaTemplate KafkaTemplate used to send messages to Kafka
     */
    @Autowired
    public OrderProducerService(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    /**
     * Sends an order to Kafka synchronously and returns true if successful, false otherwise.
     *
     * @param order the order to send
     * @return boolean indicating success or failure
     */
    public boolean sendOrder(Order order) {
        try {
            LOGGER.info("Processing order: {}", order.getOrderId());

            // Send the order and block until result is returned
            SendResult<String, Object> result = kafkaTemplate.send("order-created", order.getOrderId(), order)
                    .get();

            LOGGER.info("Order [{}] created successfully on Partition=[{}] with Offset=[{}]",
                    order.getOrderId(),
                    result.getRecordMetadata().partition(),
                    result.getRecordMetadata().offset());

            return true;

        } catch (InterruptedException | ExecutionException ex) {
            LOGGER.error("Failed to create order [{}] due to: {}", order.getOrderId(), ex.getMessage(), ex);
            return false;
        }
    }
}
