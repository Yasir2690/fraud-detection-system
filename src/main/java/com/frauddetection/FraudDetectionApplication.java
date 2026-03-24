package com.frauddetection;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FraudDetectionApplication {
    public static void main(String[] args) {
        SpringApplication.run(FraudDetectionApplication.class, args);
        System.out.println("🚀 Fraud Detection System Started!");
        System.out.println("📍 Kafka topic: transactions");
        System.out.println("📊 API: http://localhost:8080/api/transactions");
    }
}