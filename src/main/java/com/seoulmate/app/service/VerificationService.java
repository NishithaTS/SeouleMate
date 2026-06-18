package com.seoulmate.app.service;

import com.seoulmate.app.model.AppUser;
import org.springframework.stereotype.Service;

@Service
public class VerificationService {
    private final EmailService emailService;
    private final SmsService smsService;

    public VerificationService(EmailService emailService, SmsService smsService) {
        this.emailService = emailService;
        this.smsService = smsService;
    }

    public void sendVerification(AppUser user, String method, String code) {
        if ("PHONE".equalsIgnoreCase(method)) {
            if (user.getPhoneNumber() == null || user.getPhoneNumber().isBlank()) {
                throw new IllegalArgumentException("Phone number is required for phone verification.");
            }
            smsService.sendVerificationCode(user.getPhoneNumber(), code);
        } else {
            emailService.sendVerificationCode(user.getEmail(), code);
        }
    }
}
