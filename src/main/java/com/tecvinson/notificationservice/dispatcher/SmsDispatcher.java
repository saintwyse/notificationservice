package com.tecvinson.notificationservice.dispatcher;

import com.tecvinson.notificationservice.dto.NotificationMessage;

public interface SmsDispatcher {
    void send(NotificationMessage message);
}
