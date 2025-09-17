package com.tecvinson.notificationservice.processor;

import com.tecvinson.notificationservice.dispatcher.EmailDispatcher;
import com.tecvinson.notificationservice.dispatcher.SmsDispatcher;
import com.tecvinson.notificationservice.dto.NotificationMessage;
import com.tecvinson.notificationservice.entity.Channel;
import org.springframework.stereotype.Component;

@Component
public class MessageProcessor {

    private final EmailDispatcher emailDispatcher;
    private final SmsDispatcher smsDispatcher;

    public MessageProcessor(EmailDispatcher emailDispatcher,
                            SmsDispatcher smsDispatcher) {
        this.emailDispatcher = emailDispatcher;
        this.smsDispatcher = smsDispatcher;
    }

    public void processMessage(NotificationMessage message) {
        Channel channel = message.getChannel();

        switch (channel) {
            case EMAIL-> emailDispatcher.send(message);
            case SMS -> smsDispatcher.send(message);
            default -> throw new IllegalArgumentException("Unsupported channel: " + channel);
        }
    }
}