# API Contract – Campus Notification Microservice

## Base URL

```http
/api/v1/notifications
```

## Create Notification

```http
POST /api/v1/notifications
```

### Request

```json
{
  "studentId": "1042",
  "message": "Campus placement drive starts tomorrow",
  "notificationType": "Placement",
  "priority": "high"
}
```

## Get Notifications

```http
GET /api/v1/notifications?studentId=1042
```

## Get Unread Notifications

```http
GET /api/v1/notifications/unread?studentId=1042
```

## Mark as Read

```http
PATCH /api/v1/notifications/{notificationId}/read
```

## Delete Notification

```http
DELETE /api/v1/notifications/{notificationId}
```

## Notify All

```http
POST /api/v1/notifications/notify-all
```

## Priority Inbox

```http
GET /api/v1/notifications/priority-inbox?studentId=1042
```
