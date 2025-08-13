package com.viktorcode.fraud;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Data
@Table(name = "fraud_check_history")
@Builder
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Fraud {
    @Id
    @SequenceGenerator(
            name = "fraud_id_sequence",
            sequenceName = "fraud_id_sequence"
    )

    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "fraud_id_sequence"
    )
    Integer id;
    Integer customerId;
    Boolean isFraudster;
    private LocalDateTime createdAt;
}
