package com.example.bulkhead.service;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    public void processPayment() {
        System.out.println("PAYMENT START" + Thread.currentThread().getName());
        try {
            Thread.sleep(10000); // Simulación sistema lento
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("PAYMENT END" + Thread.currentThread().getName());
    }

    public void checkStatus() {
        System.out.println("STATUS OK - " + Thread.currentThread().getName());
    }

    public void fastFailPayment() {
        System.out.println("Fallback enabled" + Thread.currentThread().getName());
    }
}
