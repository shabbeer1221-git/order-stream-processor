package com.bayer.assessment.controller;

import com.bayer.assessment.model.Order;
import com.bayer.assessment.service.OrderProducerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * OrderController is a REST controller responsible for handling
 * incoming HTTP requests related to orders.
 * <p>
 * Responsibilities:
 * - Receive orders via HTTP POST requests.
 * - Forward orders to the OrderProducerService for publishing to Kafka.
 * - Log received orders and any errors during processing.
 */
@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    private static final Logger LOGGER = LoggerFactory.getLogger(OrderController.class);

    private final OrderProducerService orderProducerService;

    /**
     * Constructor-based dependency injection for OrderProducerService.
     *
     * @param orderProducerService Service responsible for sending orders to Kafka
     */
    @Autowired
    public OrderController(OrderProducerService orderProducerService) {
        this.orderProducerService = orderProducerService;
    }


    /**
     * REST endpoint to create and send an order.
     * <p>
     * Steps:
     * 1. Logs the receipt of the incoming order.
     * 2. Calls OrderProducerService to send the order to Kafka.
     * 3. Constructs a structured response with status, message, and orderId.
     * 4. Logs the result (success or failure) of sending the order.
     * 5. Returns a ResponseEntity with appropriate HTTP status:
     * - 201 CREATED for successful send
     * - 500 INTERNAL_SERVER_ERROR for failure
     *
     * @param order The Order object received in the request body
     * @return ResponseEntity<Map<String, Object>> containing status, message, and orderId
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createOrder(@RequestBody Order order) {
        Map<String, Object> response = new HashMap<>();

        boolean sent = orderProducerService.sendOrder(order);

        if (sent) {
            LOGGER.info("Order [{}] sent successfully to Kafka", order.getOrderId());
            response.put("status", "success");
            response.put("message", "Order sent successfully");
            response.put("orderId", order.getOrderId());
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } else {
            LOGGER.error("Failed to send order [{}] to Kafka", order.getOrderId());
            response.put("status", "error");
            response.put("message", "Failed to send order");
            response.put("orderId", order.getOrderId());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
