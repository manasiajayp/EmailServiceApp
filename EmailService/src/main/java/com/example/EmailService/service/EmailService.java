package com.example.EmailService.service;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final EmailSender emailSender;

    public EmailService(@Lazy EmailSender emailSender) { // @Lazy avoids circular proxy issues
        this.emailSender = emailSender;
    }

    public String sendEmail(String email) {
        try {
            return emailSender.sendEmail(email);
        } catch (Exception e) {
            return emailSender.fallbackSendEmail(email, e); // always return fallback instead of 500
        }
    }
}
