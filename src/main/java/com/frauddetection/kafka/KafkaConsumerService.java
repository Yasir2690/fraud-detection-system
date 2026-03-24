package com.frauddetection.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.frauddetection.model.Transaction;
import com.frauddetection.service.FraudDetectionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaConsumerService {
    
    private final FraudDetectionService fraudDetectionService;
    private final ObjectMapper objectMapper;
    
    @KafkaListener(topics = "${fraud.topic}", groupId = "${spring.kafka.consumer.group-id}")
    public void consume(String message) {
        log.info("📥 Received transaction from Kafka: {}", message);
        try {
            Transaction transaction = objectMapper.readValue(message, Transaction.class);
            fraudDetectionService.processTransaction(transaction);
        } catch (Exception e) {
            log.error("Error processing transaction: {}", e.getMessage());
        }
    }
}