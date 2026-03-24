package com.frauddetection.service;

import com.frauddetection.model.Transaction;
import com.frauddetection.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class FraudDetectionService {
    
    private final TransactionRepository transactionRepository;
    
    public void processTransaction(Transaction transaction) {
        log.info("🔍 Processing transaction: User={}, Amount={}, Location={}", 
            transaction.getUserId(), transaction.getAmount(), transaction.getLocation());
        
        boolean isFraud = false;
        StringBuilder fraudReason = new StringBuilder();
        
        // Rule 1: Amount > ₹50,000
        if (transaction.getAmount() > 50000) {
            isFraud = true;
            fraudReason.append("Amount exceeds ₹50,000. ");
        }
        
        // Rule 2: Multiple transactions in last 10 seconds
        LocalDateTime tenSecondsAgo = transaction.getTimestamp().minusSeconds(10);
        List<Transaction> recentTransactions = transactionRepository
            .findByUserIdAndTimestampAfter(transaction.getUserId(), tenSecondsAgo);
        
        if (recentTransactions.size() >= 3) {
            isFraud = true;
            fraudReason.append("Multiple transactions (" + (recentTransactions.size() + 1) + ") in 10 seconds. ");
        }
        
        // Rule 3: Sudden location change within 30 minutes
        Transaction lastTransaction = transactionRepository
            .findTopByUserIdOrderByTimestampDesc(transaction.getUserId());
        
        if (lastTransaction != null && !lastTransaction.getLocation().equals(transaction.getLocation())) {
            long minutesDiff = java.time.Duration.between(lastTransaction.getTimestamp(), transaction.getTimestamp()).toMinutes();
            if (minutesDiff < 30) {
                isFraud = true;
                fraudReason.append("Location changed from " + lastTransaction.getLocation() + " to " + 
                    transaction.getLocation() + " in " + minutesDiff + " minutes. ");
            }
        }
        
        // Set fraud status
        if (isFraud) {
            transaction.setFraudStatus("FRAUD");
            transaction.setFraudReason(fraudReason.toString());
            log.warn("⚠️ FRAUD DETECTED! User: {}, Amount: ₹{}, Reason: {}", 
                transaction.getUserId(), transaction.getAmount(), fraudReason);
        } else {
            transaction.setFraudStatus("NORMAL");
            log.info("✅ Transaction NORMAL: User: {}, Amount: ₹{}", 
                transaction.getUserId(), transaction.getAmount());
        }
        
        transactionRepository.save(transaction);
    }
}