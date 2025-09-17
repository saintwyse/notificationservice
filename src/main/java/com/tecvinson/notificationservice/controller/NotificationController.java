package com.tecvinson.notificationservice.controller;

import com.tecvinson.notificationservice.dto.NotificationMessage;
import com.tecvinson.notificationservice.entity.Channel;
import com.tecvinson.notificationservice.producer.NotificationProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/notifications")
//@Tag(name = "Notification Controller", description = "Sends message to notification channels")
public class NotificationController {

    private final NotificationProducer producer;

    public NotificationController(NotificationProducer producer) {
        this.producer = producer;
    }

//    @Operation(summary = "Send a notification")
    @PostMapping("/send")
    public ResponseEntity<String> sendNotification(@RequestBody NotificationMessage message) {
        producer.sendNotification(message);
        // ...send via RabbitMQ
        return ResponseEntity.ok("Sent");
    }

    // Quick canned test (replace with your test email/phone)
    @PostMapping("/send/test")
    public ResponseEntity<String> sendTest(@RequestParam Channel channel,
                                           @RequestParam String recipient) {
        NotificationMessage m = new NotificationMessage();
        m.setChannel(channel);
        m.setRecipient(recipient);
        m.setSubject(channel == Channel.EMAIL ? "Hello from Notification Service" : null);
        m.setBody("This is a test message from the Notification Service.");
        producer.sendNotification(m);
        return ResponseEntity.ok("Test message queued");
    }
}
