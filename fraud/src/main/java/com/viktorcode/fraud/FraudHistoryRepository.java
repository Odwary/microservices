package com.viktorcode.fraud;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FraudHistoryRepository
        extends JpaRepository<Fraud, Integer> {

}
