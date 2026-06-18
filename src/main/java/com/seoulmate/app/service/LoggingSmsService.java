package com.seoulmate.app.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.stereotype.Service;

@Service
@ConditionalOnMissingBean(SmsService.class)
public class LoggingSmsService implements SmsService {
    private static final Logger log = LoggerFactory.getLogger(LoggingSmsService.class);

    @Override
    public void sendVerificationCode(String phoneNumber, String code) {
        log.info("[SeoulMate] Phone verification code for {}: {}", phoneNumber, code);
    }
}
