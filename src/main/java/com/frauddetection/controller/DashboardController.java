package com.frauddetection.controller;

import com.frauddetection.model.Transaction;
import com.frauddetection.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DashboardController {
    
    private final TransactionService transactionService;
    
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        List<Transaction> allTransactions = transactionService.getAllTransactions();
        List<Transaction> fraudulent = transactionService.getFraudulentTransactions();
        
        long normalCount = allTransactions.size() - fraudulent.size();
        double fraudPercentage = allTransactions.isEmpty() ? 0 : 
            (fraudulent.size() * 100.0 / allTransactions.size());
        
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalTransactions", allTransactions.size());
        stats.put("normalCount", normalCount);
        stats.put("fraudulentCount", fraudulent.size());
        stats.put("fraudPercentage", fraudPercentage);
        
        return ResponseEntity.ok(stats);
    }
}