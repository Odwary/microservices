package com.viktorcode.notification;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Builder
@Table(name = "notification_history")
@NoArgsConstructor
@AllArgsConstructor
public class Notification {
    @Id
    @SequenceGenerator(
            name = "notification_id_sequence",
            sequenceName = "notification_id_sequence"
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "notification_id_sequence"
    )
    private Integer notificationId;
    @Column(name = "to_customer_id")
    private Integer toCustomerId;
    @Column(name = "message")
    private String message;
    @Column(name = "date_time")
    private LocalDateTime dateTime;
    @Column(name = "sender")
    private String sender;
    @Column(name = "email")
    private String email;
}
