package com.campus.notification.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public class NotifyAllRequest {

    @NotEmpty
    private List<String> studentIds;

    @NotBlank
    private String message;

    private String notificationType = "Event";
    private String priority = "medium";

    public List<String> getStudentIds() {
        return studentIds;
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

    public void setStudentIds(List<String> studentIds) {
        this.studentIds = studentIds;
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
