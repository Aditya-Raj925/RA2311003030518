package com.campus.notification.dto;

import jakarta.validation.constraints.NotBlank;

public class NotificationRequest {

    @NotBlank
    private String studentId;

    @NotBlank
    private String message;

    @NotBlank
    private String notificationType;

    private String priority = "medium";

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

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setNotificationType(String notificationType) {
        this.notificationType = notificationType;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }
}
