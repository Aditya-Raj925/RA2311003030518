# Architecture – Java Spring Boot Version

```text
Client
  |
  v
Spring Boot REST Controller
  |
  v
Notification Service
  |
  +---- MongoDB Repository
  |
  +---- Queue Service
          |
          v
      Notification Worker
          |
          +---- Email Service
```

## Components

- Controller: Handles REST APIs
- Service: Contains business logic
- Repository: Connects to MongoDB
- QueueService: Stores queue events
- Worker: Processes queued notifications
- PriorityService: Returns top priority notifications
