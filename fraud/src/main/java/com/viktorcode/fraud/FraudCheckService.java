package com.viktorcode.fraud;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class FraudCheckService {
    private final FraudHistoryRepository fraudHistoryRepository;

    public boolean isFraudulentCustomer(Integer id) {
        fraudHistoryRepository.save(Fraud.builder().
                customerId(id).
                isFraudster(false).createdAt(LocalDateTime.now()).build());
        return false;
    }
}
