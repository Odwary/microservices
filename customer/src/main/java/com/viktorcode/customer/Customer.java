package com.viktorcode.customer;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@Table(name = "customerss")
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Customer {
    @Id
    @SequenceGenerator(
            name = "customer_id_sequence",
            sequenceName = "customer_id_sequence"
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "customer_id_sequence"
    )
    private Integer id;
    @Column(name = "email", nullable = true)
    private String email;
    @Column(name = "first_name", nullable = true)
    private String firstName;
    @Column(name = "second_name", nullable = true)
    private String secondName;
    @Column(name = "age", nullable = true)
    private Integer age;
}
