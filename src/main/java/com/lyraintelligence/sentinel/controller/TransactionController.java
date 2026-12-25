package com.lyraintelligence.sentinel.controller;


import com.lyraintelligence.sentinel.domain.entity.Transaction;
import com.lyraintelligence.sentinel.dto.TransferRequest;
import com.lyraintelligence.sentinel.dto.TransferResponse;
import com.lyraintelligence.sentinel.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/transfer")
    public ResponseEntity<TransferResponse> transfer(@Valid @RequestBody TransferRequest request) {
        Transaction tx = transactionService.transferFunds(
                request.sourceAccountNumber(),
                request.targetAccountNumber(),
                request.amount(),
                request.idempotencyKey()
        );

        TransferResponse response = new TransferResponse(
                tx.getTransactionRef(),
                tx.getSourceAccount().getAccountNumber(),
                tx.getTargetAccount().getAccountNumber(),
                tx.getAmount(),
                tx.getStatus(),
                tx.getRiskScore()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}