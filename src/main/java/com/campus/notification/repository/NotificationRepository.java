package com.campus.notification.repository;

import com.campus.notification.model.Notification;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface NotificationRepository extends MongoRepository<Notification, String> {

    List<Notification> findByStudentIdOrderByCreatedAtDesc(String studentId);

    List<Notification> findByStudentIdAndIsReadOrderByCreatedAtDesc(String studentId, boolean isRead);

    List<Notification> findByNotificationTypeAndCreatedAtAfter(String notificationType, LocalDateTime createdAt);
}
