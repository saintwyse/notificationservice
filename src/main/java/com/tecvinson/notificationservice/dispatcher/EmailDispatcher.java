package com.tecvinson.notificationservice.dispatcher;

import com.tecvinson.notificationservice.dto.NotificationMessage;

public interface EmailDispatcher {
    void send(NotificationMessage message);
}
