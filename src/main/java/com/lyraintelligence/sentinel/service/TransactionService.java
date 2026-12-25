package com.lyraintelligence.sentinel.service;

import com.lyraintelligence.sentinel.domain.entity.Account;
import com.lyraintelligence.sentinel.domain.entity.Transaction;
import com.lyraintelligence.sentinel.domain.enums.RiskLevel;
import com.lyraintelligence.sentinel.domain.enums.TransactionStatus;
import com.lyraintelligence.sentinel.exception.AccountNotFoundException;
import com.lyraintelligence.sentinel.exception.DuplicateTransactionException;
import com.lyraintelligence.sentinel.exception.TransactionBlockedException;
import com.lyraintelligence.sentinel.repository.AccountRepository;
import com.lyraintelligence.sentinel.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class TransactionService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final RiskEngineService riskEngineService;
    private final AuditService auditService;

    public TransactionService(
            AccountRepository accountRepository,
            TransactionRepository transactionRepository,
            RiskEngineService riskEngineService,
            AuditService auditService) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        this.riskEngineService = riskEngineService;
        this.auditService = auditService;
    }

    @Transactional
    public Transaction transferFunds(
            String sourceAccountNumber,
            String targetAccountNumber,
            BigDecimal amount,
            String idempotencyKey) {

        // 1. Duplicate request check (Idempotency)
        if (transactionRepository.existsByIdempotencyKey(idempotencyKey)) {
            throw new DuplicateTransactionException("Duplicate transaction detected for key: " + idempotencyKey);
        }

        // 2. Find Source & Target accounts
        Account source = accountRepository.findByAccountNumber(sourceAccountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Source account not found: " + sourceAccountNumber));

        Account target = accountRepository.findByAccountNumber(targetAccountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Target account not found: " + targetAccountNumber));

        String txRef = "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        // 3. Evaluate Risk Engine
        RiskEngineService.RiskAssessment risk = riskEngineService.evaluateRisk(source, target, amount);

        if (risk.blocked()) {
            auditService.logEvent(
                    "TRANSACTION_BLOCKED",
                    sourceAccountNumber,
                    txRef,
                    String.join(", ", risk.reasons()),
                    "Score: " + risk.score() + " | Blocked by Risk Engine",
                    RiskLevel.HIGH,
                    "API"
            );
            throw new TransactionBlockedException(
                    "Transaction blocked by Risk Engine: " + String.join(", ", risk.reasons()),
                    risk.score()
            );
        }

        // 4. Perform Rich Domain Model operations (balance checks inside Entity!)
        source.debit(amount);
        target.credit(amount);

        accountRepository.save(source);
        accountRepository.save(target);

        // 5. Save Transaction record
        Transaction tx = new Transaction(
                txRef,
                idempotencyKey,
                source,
                target,
                amount,
                TransactionStatus.APPROVED,
                risk.score()
        );
        Transaction savedTx = transactionRepository.save(tx);

        // 6. Audit Log
        auditService.logEvent(
                "TRANSFER_COMPLETED",
                sourceAccountNumber,
                txRef,
                risk.score() > 0 ? String.join(", ", risk.reasons()) : "NONE",
                "Transferred " + amount + " to " + targetAccountNumber + " | Risk Score: " + risk.score(),
                risk.score() >= 40 ? RiskLevel.MEDIUM : RiskLevel.LOW,
                "API"
        );

        return savedTx;
    }
}