package com.campus.notification.worker;

import com.campus.notification.service.EmailService;
import com.campus.notification.service.NotificationService;
import com.campus.notification.service.QueueService;
import org.springframework.stereotype.Component;

@Component
public class NotificationWorker {

    private static final int MAX_RETRIES = 3;

    private final QueueService queueService;
    private final NotificationService notificationService;
    private final EmailService emailService;

    public NotificationWorker(
            QueueService queueService,
            NotificationService notificationService,
            EmailService emailService
    ) {
        this.queueService = queueService;
        this.notificationService = notificationService;
        this.emailService = emailService;
    }

    public void processQueue() {
        QueueService.NotificationEvent event;

        while ((event = queueService.consume()) != null) {
            boolean success = processEvent(event);

            if (!success) {
                retry(event);
            }
        }
    }

    private boolean processEvent(QueueService.NotificationEvent event) {
        try {
            notificationService.saveNotification(
                    event.getStudentId(),
                    event.getMessage(),
                    event.getNotificationType(),
                    event.getPriority()
            );

            emailService.sendEmail(
                    event.getStudentId(),
                    "New " + event.getNotificationType() + " Notification",
                    event.getMessage()
            );

            return true;

        } catch (Exception exception) {
            System.out.println("Failed to process notification: " + exception.getMessage());
            return false;
        }
    }

    private void retry(QueueService.NotificationEvent event) {
        for (int attempt = 1; attempt <= MAX_RETRIES; attempt++) {
            System.out.println("Retry attempt " + attempt + " for student " + event.getStudentId());

            if (processEvent(event)) {
                return;
            }
        }

        sendToDeadLetterQueue(event);
    }

    private void sendToDeadLetterQueue(QueueService.NotificationEvent event) {
        System.out.println("Moved to Dead Letter Queue: " + event.getStudentId());
    }
}
