package com.frauddetection.controller;

import com.frauddetection.model.Transaction;
import com.frauddetection.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TransactionController {
    
    private final TransactionService transactionService;
    
    @PostMapping("/send")
    public ResponseEntity<Map<String, String>> sendTransaction(@RequestBody Transaction transaction) {
        transaction.setTimestamp(LocalDateTime.now());
        transactionService.sendToKafka(transaction);
        
        Map<String, String> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Transaction sent to Kafka for processing");
        response.put("transactionId", transaction.getUserId() + "-" + System.currentTimeMillis());
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/all")
    public ResponseEntity<List<Transaction>> getAllTransactions() {
        return ResponseEntity.ok(transactionService.getAllTransactions());
    }
    
    @GetMapping("/fraudulent")
    public ResponseEntity<List<Transaction>> getFraudulentTransactions() {
        return ResponseEntity.ok(transactionService.getFraudulentTransactions());
    }
    
    @GetMapping("/recent")
    public ResponseEntity<List<Transaction>> getRecentTransactions() {
        return ResponseEntity.ok(transactionService.getRecentTransactions(20));
    }
}