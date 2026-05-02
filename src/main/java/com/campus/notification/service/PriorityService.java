package com.campus.notification.service;

import com.campus.notification.model.Notification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class PriorityService {

    private static final Map<String, Integer> PRIORITY_MAP = Map.of(
            "Placement", 3,
            "Result", 2,
            "Event", 1
    );

    public List<Notification> getTopNotifications(List<Notification> notifications, int topN) {
        PriorityQueue<Notification> heap = new PriorityQueue<>(this::compareNotifications);

        for (Notification notification : notifications) {
            if (heap.size() < topN) {
                heap.offer(notification);
            } else if (compareNotifications(notification, heap.peek()) > 0) {
                heap.poll();
                heap.offer(notification);
            }
        }

        List<Notification> result = new ArrayList<>(heap);
        result.sort((a, b) -> compareNotifications(b, a));
        return result;
    }

    private int compareNotifications(Notification a, Notification b) {
        int priorityA = PRIORITY_MAP.getOrDefault(a.getNotificationType(), 0);
        int priorityB = PRIORITY_MAP.getOrDefault(b.getNotificationType(), 0);

        if (priorityA != priorityB) {
            return Integer.compare(priorityA, priorityB);
        }

        LocalDateTime timeA = a.getCreatedAt();
        LocalDateTime timeB = b.getCreatedAt();

        return timeA.compareTo(timeB);
    }
}
