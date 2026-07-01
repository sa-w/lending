package com.lending.application.modules.notification;

import com.lending.application.ApiResponse;
import com.lending.application.modules.customerProfile.CustomersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationServiceImplementation implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final CustomersRepository customersRepository;

    @Override
    public void notifyEvent(Long customerId, Long loanId, String eventType, String message) {
        NotificationEntity entity = new NotificationEntity();
        entity.setCustomerId(customerId);
        entity.setLoanId(loanId);
        entity.setEventType(eventType);
        entity.setMessage(message);
        entity.setSentAt(LocalDateTime.now());

        NotificationChannel channel = customersRepository.findById(customerId)
                .map(customer -> NotificationChannel.valueOf(customer.getPreferredChannel()))
                .orElse(NotificationChannel.EMAIL);
        entity.setChannel(channel);

        notificationRepository.save(entity);
    }

    @Override
    public ApiResponse<List<NotificationResponse>> getCustomerNotifications(Long customerId) {
        List<NotificationResponse> data = notificationRepository.findByCustomerId(customerId)
                .stream()
                .map(this::toResponse)
                .toList();

        ApiResponse<List<NotificationResponse>> response = new ApiResponse<>();
        response.setStatus(true);
        response.setMessage("Notifications found");
        response.setData(data);
        return response;
    }

    private NotificationResponse toResponse(NotificationEntity entity) {
        return NotificationResponse.builder()
                .id(entity.getId())
                .customerId(entity.getCustomerId())
                .loanId(entity.getLoanId())
                .eventType(entity.getEventType())
                .channel(entity.getChannel())
                .message(entity.getMessage())
                .sentAt(entity.getSentAt())
                .build();
    }
}

