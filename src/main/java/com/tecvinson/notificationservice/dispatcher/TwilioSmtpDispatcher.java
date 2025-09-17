package com.tecvinson.notificationservice.dispatcher;

import com.tecvinson.notificationservice.dto.NotificationMessage;
import com.twilio.Twilio;
import com.twilio.exception.ApiException;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class TwilioSmtpDispatcher implements SmsDispatcher {


    @Value("${twilio.account.sid}")
    private String accountSid;

    @Value("${twilio.auth.token}")
    private String authToken;

    @Value("${twilio.phone.number}")
    private String fromNumber;

    @PostConstruct
    public void init() {
        Twilio.init(accountSid, authToken);
    }

    @Override
    public void send(NotificationMessage message) {
        try {
            Message.creator(
                    new PhoneNumber(message.getRecipient()),
                    new PhoneNumber(fromNumber),
                    message.getBody()
            ).create();
        }catch (ApiException e) {
            if (e.getMessage().contains("exceeded the 9 daily messages limit")) {
                System.err.println("Twilio daily SMS limit reached. Skipping SMS for now.");
                // ✅ Don’t rethrow – stop infinite loop
                // Optionally: fallback to Email or just log to DB
            } else {
                throw e; // Let other errors bubble up
            }
        }
    }

//    @Value("${twilio.phone.number}")
//    private String fromNumber;
//
//    @Override
//    public void send(NotificationMessage message) {
//        Message.creator(
//                new PhoneNumber(message.getRecipient()),
//                new PhoneNumber(fromNumber),
//                message.getBody()
//        ).create();
//    }
}
