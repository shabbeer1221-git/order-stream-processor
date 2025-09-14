package com.bayer.assessment;

import com.bayer.assessment.controller.OrderController;
import com.bayer.assessment.model.Order;
import com.bayer.assessment.service.OrderProducerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class OrderControllerTest {

    @Mock
    private OrderProducerService orderProducerService;

    @InjectMocks
    private OrderController orderController;

    private Order order;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        order = new Order("user1", "order1", "Laptop", 2, 1500.0);
    }

    @Test
    void testCreateOrder_Success() {
        // Mock the service to return true (order sent successfully)
        when(orderProducerService.sendOrder(order)).thenReturn(true);

        ResponseEntity<Map<String, Object>> response = orderController.createOrder(order);

        // Assert HTTP status
        assertEquals(HttpStatus.CREATED, response.getStatusCode());

        // Assert response body
        Map<String, Object> body = response.getBody();
        assertEquals("success", body.get("status"));
        assertEquals("Order sent successfully", body.get("message"));
        assertEquals(order.getOrderId(), body.get("orderId"));
    }

    @Test
    void testCreateOrder_Failure() {
        // Mock the service to return false (order failed)
        when(orderProducerService.sendOrder(order)).thenReturn(false);

        ResponseEntity<Map<String, Object>> response = orderController.createOrder(order);

        // Assert HTTP status
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());

        // Assert response body
        Map<String, Object> body = response.getBody();
        assertEquals("error", body.get("status"));
        assertEquals("Failed to send order", body.get("message"));
        assertEquals(order.getOrderId(), body.get("orderId"));
    }
}
