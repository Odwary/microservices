package com.viktorcode.clients.notification;


public record NotificationRequest(
        Integer toCustomerId,
        String notificationText,
        String customerEmail) {
}
