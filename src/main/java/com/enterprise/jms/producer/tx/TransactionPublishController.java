package com.enterprise.jms.producer.tx;

import com.enterprise.jms.producer.model.TransactionPublishResponse;
import com.enterprise.jms.producer.model.TransactionRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/jms/tx")
public class TransactionPublishController {
    private final TransactionPublisher publisher;

    public TransactionPublishController(TransactionPublisher publisher) {
        this.publisher = publisher;
    }

    @PostMapping("/publish")
    public ResponseEntity<TransactionPublishResponse> publish(@RequestBody TransactionRequest request) {
        publisher.publish(request);
        return ResponseEntity.ok(new TransactionPublishResponse("PUBLISHED", request.transactionId()));
    }
}
