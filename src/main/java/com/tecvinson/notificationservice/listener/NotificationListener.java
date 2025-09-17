package com.tecvinson.notificationservice.listener;

import com.tecvinson.notificationservice.config.RabbitMQConfig;
import com.tecvinson.notificationservice.dto.NotificationMessage;
import com.tecvinson.notificationservice.processor.MessageProcessor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationListener {

    private static final Logger log = LoggerFactory.getLogger(NotificationListener.class);
    private final MessageProcessor messageProcessor;

    public NotificationListener(MessageProcessor messageProcessor) {
        this.messageProcessor = messageProcessor;
    }

    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void receiveNotification(NotificationMessage message) {
        log.info("Received notification -> to={}, channel={}, subject={}",
                message.getRecipient(), message.getChannel(), message.getSubject());
        messageProcessor.processMessage(message); // routes to EMAIL or SMS
    }

//    @RabbitListener(queues = RabbitMQConfig.QUEUE)
//    public void receiveNotification(NotificationMessage message) {
//        System.out.println("Received notification:");
//        System.out.println("To: " + message.getRecipient());
//        System.out.println("Via: " + message.getChannel());
//        System.out.println("Message: " + message.getBody());
//
//        // TODO: Dispatch to email/SMS
//    }
}
