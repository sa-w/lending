package com.lending.application.modules.notification;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "NOTIFICATIONS")
@Data
public class NotificationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "CUSTOMER_ID")
    private Long customerId;

    @Column(name = "LOAN_ID")
    private Long loanId;

    @Column(name = "EVENT_TYPE")
    private String eventType;

    @Enumerated(EnumType.STRING)
    @Column(name = "CHANNEL")
    private NotificationChannel channel;

    @Column(name = "MESSAGE", length = 1500)
    private String message;

    @Column(name = "SENT_AT")
    private LocalDateTime sentAt;
}

