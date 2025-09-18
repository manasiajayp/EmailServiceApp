package com.example.EmailService.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.stereotype.Service;

@Service
public class EmailSender {

    @CircuitBreaker(name = "emailService", fallbackMethod = "fallbackSendEmail")
    @Retry(name = "emailService")
    public String sendEmail(String userEmail) {
        System.out.println("Trying to send email to: " + userEmail);

        // Simulate random failure
        if (Math.random() < 0.5) {
            System.out.println("Simulated failure occurred!");
            throw new RuntimeException("Simulated failure");
        }

        return "Email sent to " + userEmail;
    }

    // Fallback method must match original method + Throwable
    public String fallbackSendEmail(String userEmail, Throwable t) {
        System.out.println("Fallback triggered for: " + userEmail + " due to: " + t.getMessage());
        return "Email service is down. Could not send email to " + userEmail;
    }
}
