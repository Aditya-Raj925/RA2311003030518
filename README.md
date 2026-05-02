# Campus Notification Microservice - Java Spring Boot

A Java Spring Boot backend project for managing campus notifications such as placement updates, event announcements, and result notifications.

## Features

- Create notification
- Get notifications by student
- Get unread notifications
- Mark notification as read
- Delete notification
- Notify multiple students using queue-style service
- Priority inbox using heap logic
- MongoDB database support

## Tech Stack

- Java 17
- Spring Boot
- Spring Web
- Spring Data MongoDB
- Maven
- JUnit 5

## Run Project

```bash
mvn clean install
mvn spring-boot:run
```

Server runs on:

```text
http://localhost:8080
```

## Base API

```text
/api/v1/notifications
```
