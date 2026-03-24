package com.frauddetection.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaProducerService {
    
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;
    
    @Value("${fraud.topic}")
    private String topic;
    
    public void sendTransaction(Object transaction) {
        try {
            String message = objectMapper.writeValueAsString(transaction);
            log.info("📤 Sending transaction to Kafka: {}", message);
            kafkaTemplate.send(topic, message);
        } catch (Exception e) {
            log.error("Error sending transaction to Kafka: {}", e.getMessage());
        }
    }
}