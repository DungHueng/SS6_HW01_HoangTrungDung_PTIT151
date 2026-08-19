package com.example.hw01.dto;

public record TransferResponse(
        String transactionId,
        TransactionStatus status,
        String message
) {
    public enum TransactionStatus {
        SUCCESS,
        FAILED
    }
}