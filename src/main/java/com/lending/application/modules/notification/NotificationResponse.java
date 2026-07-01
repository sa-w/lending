package com.lending.application.modules.notification;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class NotificationResponse {
    private Long id;
    private Long customerId;
    private Long loanId;
    private String eventType;
    private NotificationChannel channel;
    private String message;
    private LocalDateTime sentAt;
}

