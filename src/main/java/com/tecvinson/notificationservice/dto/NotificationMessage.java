package com.tecvinson.notificationservice.dto;

import com.tecvinson.notificationservice.entity.Channel;
import lombok.Data;

@Data
public class NotificationMessage {

    private Channel channel;
    private String recipient;
    private String subject;
    private String body;

}

