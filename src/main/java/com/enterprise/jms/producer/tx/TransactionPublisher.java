package com.enterprise.jms.producer.tx;

import com.enterprise.jms.producer.model.TransactionRequest;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

@Service
public class TransactionPublisher {
    private static final String REQUEST_QUEUE = "banking.tx.requests";

    private final JmsTemplate jmsTemplate;

    public TransactionPublisher(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    public void publish(TransactionRequest request) {
        jmsTemplate.convertAndSend(REQUEST_QUEUE, request);
    }
}
