package com.infy.store;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service("email")
@Primary
public class EmailNotificationsService implements NotificationService {
    @Override
    public void sent(String message) {
        System.out.println("Sending email: " + message);
    }
}
