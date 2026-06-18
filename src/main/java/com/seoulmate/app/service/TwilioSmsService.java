package com.seoulmate.app.service;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

@Service
@ConditionalOnProperty(prefix = "twilio", name = "account-sid")
public class TwilioSmsService implements SmsService {
    private final String fromPhone;

    public TwilioSmsService(@Value("${twilio.account-sid}") String accountSid,
                            @Value("${twilio.auth-token}") String authToken,
                            @Value("${twilio.from-phone}") String fromPhone) {
        this.fromPhone = fromPhone;
        Twilio.init(accountSid, authToken);
    }

    @Override
    public void sendVerificationCode(String phoneNumber, String code) {
        Message.creator(new PhoneNumber(phoneNumber), new PhoneNumber(fromPhone),
                "Your SeoulMate verification code is: " + code)
                .create();
    }
}
