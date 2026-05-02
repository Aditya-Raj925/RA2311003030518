package com.campus.notification;

import com.campus.notification.model.Notification;
import com.campus.notification.service.PriorityService;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PriorityServiceTest {

    @Test
    void testPriorityInboxOrder() {
        PriorityService priorityService = new PriorityService();

        Notification event = new Notification("1042", "College Fest", "Event", "low");
        event.setCreatedAt(LocalDateTime.of(2026, 5, 1, 9, 0));

        Notification placementA = new Notification("1042", "Company A hiring", "Placement", "high");
        placementA.setCreatedAt(LocalDateTime.of(2026, 5, 1, 10, 0));

        Notification result = new Notification("1042", "Result announced", "Result", "medium");
        result.setCreatedAt(LocalDateTime.of(2026, 5, 1, 11, 0));

        Notification placementB = new Notification("1042", "Company B hiring", "Placement", "high");
        placementB.setCreatedAt(LocalDateTime.of(2026, 5, 1, 12, 0));

        List<Notification> top = priorityService.getTopNotifications(
                List.of(event, placementA, result, placementB),
                2
        );

        assertEquals("Company B hiring", top.get(0).getMessage());
        assertEquals("Company A hiring", top.get(1).getMessage());
    }
}
