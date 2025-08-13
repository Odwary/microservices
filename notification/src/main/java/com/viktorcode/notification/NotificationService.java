package com.viktorcode.notification;

import com.viktorcode.clients.notification.NotificationRequest;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class NotificationService {
   private final NotificationRepository repository;

    public void send(NotificationRequest request){
        repository.save(Notification.builder().
                toCustomerId(request.toCustomerId()).
                message(request.notificationText()).
                dateTime(LocalDateTime.now()).
                email(request.customerEmail()).sender("viktor").build());
    }
}
