package com.campus.notification.service;

import com.campus.notification.dto.NotificationRequest;
import com.campus.notification.model.Notification;
import com.campus.notification.repository.NotificationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public Notification createNotification(NotificationRequest request) {
        Notification notification = new Notification(
                request.getStudentId(),
                request.getMessage(),
                request.getNotificationType(),
                request.getPriority()
        );

        return notificationRepository.save(notification);
    }

    public List<Notification> getNotifications(String studentId, Boolean isRead) {
        if (isRead != null) {
            return notificationRepository.findByStudentIdAndIsReadOrderByCreatedAtDesc(studentId, isRead);
        }

        return notificationRepository.findByStudentIdOrderByCreatedAtDesc(studentId);
    }

    public List<Notification> getUnreadNotifications(String studentId) {
        return notificationRepository.findByStudentIdAndIsReadOrderByCreatedAtDesc(studentId, false);
    }

    public boolean markAsRead(String notificationId) {
        return notificationRepository.findById(notificationId).map(notification -> {
            notification.setRead(true);
            notificationRepository.save(notification);
            return true;
        }).orElse(false);
    }

    public boolean deleteNotification(String notificationId) {
        if (!notificationRepository.existsById(notificationId)) {
            return false;
        }

        notificationRepository.deleteById(notificationId);
        return true;
    }

    public Notification saveNotification(String studentId, String message, String notificationType, String priority) {
        Notification notification = new Notification(studentId, message, notificationType, priority);
        return notificationRepository.save(notification);
    }
}
