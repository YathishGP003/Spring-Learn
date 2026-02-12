package com.infy.store;

import org.springframework.stereotype.Service;

@Service
public class SMSNotificationsSerice implements NotificationService {
    @Override
    public void sent(String message) {
        System.out.println("Sending SMS: " + message);
    }
}
