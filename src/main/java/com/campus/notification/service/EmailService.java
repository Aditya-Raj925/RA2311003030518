package com.campus.notification.service;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class EmailService {

    private final Map<String, String> studentEmailMap = Map.of(
            "1042", "student1042@example.com",
            "1043", "student1043@example.com",
            "1044", "student1044@example.com"
    );

    public boolean sendEmail(String studentId, String subject, String message) {
        String email = studentEmailMap.get(studentId);

        if (email == null) {
            System.out.println("Email not found for student: " + studentId);
            return false;
        }

        System.out.println("Email sent to " + email);
        System.out.println("Subject: " + subject);
        System.out.println("Message: " + message);

        return true;
    }
}
