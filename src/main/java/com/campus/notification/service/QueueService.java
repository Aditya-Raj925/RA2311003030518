package com.campus.notification.service;

import com.campus.notification.dto.NotifyAllRequest;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.Queue;

@Service
public class QueueService {

    private final Queue<NotificationEvent> notificationQueue = new LinkedList<>();

    public void publish(NotificationEvent event) {
        notificationQueue.offer(event);
    }

    public NotificationEvent consume() {
        return notificationQueue.poll();
    }

    public int size() {
        return notificationQueue.size();
    }

    public int notifyAllStudents(NotifyAllRequest request) {
        for (String studentId : request.getStudentIds()) {
            NotificationEvent event = new NotificationEvent(
                    studentId,
                    request.getMessage(),
                    request.getNotificationType(),
                    request.getPriority()
            );

            publish(event);
        }

        return request.getStudentIds().size();
    }

    public static class NotificationEvent {
        private String studentId;
        private String message;
        private String notificationType;
        private String priority;

        public NotificationEvent() {
        }

        public NotificationEvent(String studentId, String message, String notificationType, String priority) {
            this.studentId = studentId;
            this.message = message;
            this.notificationType = notificationType;
            this.priority = priority;
        }

        public String getStudentId() {
            return studentId;
        }

        public String getMessage() {
            return message;
        }

        public String getNotificationType() {
            return notificationType;
        }

        public String getPriority() {
            return priority;
        }
    }
}
