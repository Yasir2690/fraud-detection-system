package com.frauddetection.service;

import com.frauddetection.kafka.KafkaProducerService;
import com.frauddetection.model.Transaction;
import com.frauddetection.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {
    
    private final KafkaProducerService kafkaProducer;
    private final TransactionRepository transactionRepository;
    
    public void sendToKafka(Transaction transaction) {
        if (transaction.getTimestamp() == null) {
            transaction.setTimestamp(LocalDateTime.now());
        }
        kafkaProducer.sendTransaction(transaction);
    }
    
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }
    
    public List<Transaction> getFraudulentTransactions() {
        return transactionRepository.findByFraudStatus("FRAUD");
    }
    
    public List<Transaction> getRecentTransactions(int limit) {
        return transactionRepository.findAll().stream()
            .sorted((t1, t2) -> t2.getTimestamp().compareTo(t1.getTimestamp()))
            .limit(limit)
            .toList();
    }
}