package com.seoulmate.app.service;

public interface SmsService {
    void sendVerificationCode(String phoneNumber, String code);
}
