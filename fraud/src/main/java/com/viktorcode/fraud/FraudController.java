package com.viktorcode.fraud;

import com.viktorcode.clients.fraud.FraudCheckResponse;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/fraud-check")
@AllArgsConstructor
@Slf4j
public class FraudController {
    private final FraudCheckService fraudCheckService;

    @GetMapping(path = "{customerId}")
    public FraudCheckResponse isFraudster(@PathVariable("customerId")
                                          Integer id) {
        boolean isFraudulentCustomer =
                fraudCheckService.isFraudulentCustomer(id);
        log.info("fraud checked for customer {}", id);
        return new FraudCheckResponse(isFraudulentCustomer);
    }
}
