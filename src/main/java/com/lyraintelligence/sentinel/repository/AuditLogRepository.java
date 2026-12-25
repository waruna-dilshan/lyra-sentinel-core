package com.lyraintelligence.sentinel.repository;

import com.lyraintelligence.sentinel.domain.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
    List<AuditLog> findByAccountNumberOrderByCreatedAtDesc(String accountNumber);
    List<AuditLog> findByTransactionRef(String transactionRef);
}
