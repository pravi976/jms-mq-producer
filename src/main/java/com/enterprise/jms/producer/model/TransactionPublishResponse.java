package com.enterprise.jms.producer.model;

public record TransactionPublishResponse(
        String status,
        String transactionId
) {}
