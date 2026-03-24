package com.frauddetection.repository;

import com.frauddetection.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByFraudStatus(String fraudStatus);
    List<Transaction> findByUserIdAndTimestampAfter(String userId, LocalDateTime timestamp);
    Transaction findTopByUserIdOrderByTimestampDesc(String userId);
}