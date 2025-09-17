package com.tecvinson.notificationservice.dispatcher;

import com.tecvinson.notificationservice.dto.NotificationMessage;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class SmtpEmailDispatcher implements EmailDispatcher {

    private final JavaMailSender mailSender;

    public SmtpEmailDispatcher(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void send(NotificationMessage message) {
        try {
            SimpleMailMessage mail = new SimpleMailMessage();
            mail.setTo(message.getRecipient());
            mail.setSubject(message.getSubject() != null ? message.getSubject() : "Notification");
            mail.setText(message.getBody());

            mailSender.send(mail);
            System.out.println("✅ Email sent successfully to " + message.getRecipient());

        } catch (MailException e) {
            // Handles SMTP/auth/connection failures
            System.err.println("❌ Failed to send email to " + message.getRecipient() + ": " + e.getMessage());
            // Don’t rethrow → prevents infinite RabbitMQ retry loop
            // Optionally log to DB for auditing or trigger fallback channel
        } catch (Exception e) {
            System.err.println("⚠️ Unexpected error while sending email: " + e.getMessage());
            // Same here: don’t rethrow to stop blinking console
        }
    }

}
