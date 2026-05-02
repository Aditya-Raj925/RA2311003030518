package com.campus.notification.controller;

import com.campus.notification.dto.ApiResponse;
import com.campus.notification.dto.NotificationRequest;
import com.campus.notification.dto.NotifyAllRequest;
import com.campus.notification.model.Notification;
import com.campus.notification.service.NotificationService;
import com.campus.notification.service.PriorityService;
import com.campus.notification.service.QueueService;
import com.campus.notification.worker.NotificationWorker;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController {

    private final NotificationService notificationService;
    private final QueueService queueService;
    private final PriorityService priorityService;
    private final NotificationWorker notificationWorker;

    public NotificationController(
            NotificationService notificationService,
            QueueService queueService,
            PriorityService priorityService,
            NotificationWorker notificationWorker
    ) {
        this.notificationService = notificationService;
        this.queueService = queueService;
        this.priorityService = priorityService;
        this.notificationWorker = notificationWorker;
    }

    @PostMapping
    public ApiResponse<Notification> createNotification(@Valid @RequestBody NotificationRequest request) {
        Notification notification = notificationService.createNotification(request);
        return ApiResponse.success("Notification created successfully", notification);
    }

    @GetMapping
    public ApiResponse<List<Notification>> getNotifications(
            @RequestParam String studentId,
            @RequestParam(required = false) Boolean isRead
    ) {
        List<Notification> notifications = notificationService.getNotifications(studentId, isRead);
        return ApiResponse.success("Notifications fetched successfully", notifications);
    }

    @GetMapping("/unread")
    public ApiResponse<Map<String, Object>> getUnreadNotifications(@RequestParam String studentId) {
        List<Notification> notifications = notificationService.getUnreadNotifications(studentId);

        return ApiResponse.success("Unread notifications fetched successfully", Map.of(
                "unreadCount", notifications.size(),
                "notifications", notifications
        ));
    }

    @PatchMapping("/{notificationId}/read")
    public ApiResponse<String> markAsRead(@PathVariable String notificationId) {
        boolean updated = notificationService.markAsRead(notificationId);

        if (!updated) {
            return ApiResponse.error("Notification not found");
        }

        return ApiResponse.success("Notification marked as read", null);
    }

    @DeleteMapping("/{notificationId}")
    public ApiResponse<String> deleteNotification(@PathVariable String notificationId) {
        boolean deleted = notificationService.deleteNotification(notificationId);

        if (!deleted) {
            return ApiResponse.error("Notification not found");
        }

        return ApiResponse.success("Notification deleted successfully", null);
    }

    @PostMapping("/notify-all")
    public ApiResponse<Map<String, Object>> notifyAllStudents(@Valid @RequestBody NotifyAllRequest request) {
        int totalEvents = queueService.notifyAllStudents(request);
        notificationWorker.processQueue();

        return ApiResponse.success("Notification request accepted", Map.of(
                "status", "queued",
                "totalEvents", totalEvents
        ));
    }

    @GetMapping("/priority-inbox")
    public ApiResponse<List<Notification>> priorityInbox(@RequestParam String studentId) {
        List<Notification> notifications = notificationService.getNotifications(studentId, null);
        List<Notification> topNotifications = priorityService.getTopNotifications(notifications, 10);

        return ApiResponse.success("Priority inbox fetched successfully", topNotifications);
    }
}
