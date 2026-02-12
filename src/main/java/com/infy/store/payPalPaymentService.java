package com.infy.store;

import org.springframework.stereotype.Service;

//@Service("paypal")
public class payPalPaymentService implements PaymentService {

    @Override
    public void processPayment(double amount) {
        System.out.println("Paypal");
        System.out.println("Amount : " + amount);
    }
}
