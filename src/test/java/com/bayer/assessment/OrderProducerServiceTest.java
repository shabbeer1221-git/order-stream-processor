package com.bayer.assessment;

import com.bayer.assessment.model.Order;
import com.bayer.assessment.service.OrderProducerService;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

class OrderProducerServiceTest {

    @Mock
    private KafkaTemplate<String, Object> kafkaTemplate;

    @InjectMocks
    private OrderProducerService orderProducerService;

    private Order order;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        order = new Order("user1", "order1", "Laptop", 2, 1500.0);
    }

    @Test
    void testSendOrder_Success() throws ExecutionException, InterruptedException {
        // Mock successful Kafka send
        SendResult<String, Object> sendResult = mock(SendResult.class);
        RecordMetadata metadata = new RecordMetadata(
                new org.apache.kafka.common.TopicPartition("order-created", 0),
                0, 0, 0, 0L, 0, 0
        );
        when(sendResult.getRecordMetadata()).thenReturn(metadata);
        CompletableFuture<SendResult<String, Object>> future = CompletableFuture.completedFuture(sendResult);

        when(kafkaTemplate.send("order-created", order.getOrderId(), order)).thenReturn(future);

        boolean result = orderProducerService.sendOrder(order);

        assertTrue(result);
        verify(kafkaTemplate, times(1)).send("order-created", order.getOrderId(), order);
    }

    @Test
    void testSendOrder_Failure() throws ExecutionException, InterruptedException {
        // Mock Kafka send failure
        CompletableFuture<SendResult<String, Object>> future = new CompletableFuture<>();
        future.completeExceptionally(new ExecutionException("Kafka error", new Throwable()));

        when(kafkaTemplate.send("order-created", order.getOrderId(), order)).thenReturn(future);

        boolean result = orderProducerService.sendOrder(order);

        assertFalse(result);
        verify(kafkaTemplate, times(1)).send("order-created", order.getOrderId(), order);
    }
}
