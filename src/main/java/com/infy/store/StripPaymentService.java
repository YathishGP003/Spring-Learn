package com.infy.store;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;

//@Service("strip")
//@Primary
public class StripPaymentService implements PaymentService {
    @Value("${stripe.apiUrl}")
    private String apiUrl;

    @Value("${stripe.enabled}")
    private boolean enabled;

    @Value("${stripe.timeout:3000}")
    private int timeout;

    @Value("${stripe.supported-currencies}")
    private List<String> supportedCurrency;

    @Override
    public void processPayment(double amount) {
        System.out.println("Strip");
        System.out.println("API Url: " + apiUrl);
        System.out.println("Enabled : " + enabled);
        System.out.println("Timeout : " + timeout);
        System.out.println("Currency : "+ supportedCurrency);
        System.out.println("Amount : " + amount);
    }
}
