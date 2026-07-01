package com.lending.application.modules.notification;

import com.lending.application.ApiResponse;

import java.util.List;

public interface NotificationService {
    void notifyEvent(Long customerId, Long loanId, String eventType, String message);
    ApiResponse<List<NotificationResponse>> getCustomerNotifications(Long customerId);
}

