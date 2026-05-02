# Database Schema – Java Version

## MongoDB Collection

```text
notifications
```

## Document

```json
{
  "_id": "ObjectId",
  "studentId": "1042",
  "message": "Campus placement drive starts tomorrow",
  "notificationType": "Placement",
  "priority": "high",
  "isRead": false,
  "createdAt": "2026-05-02T10:30:00"
}
```

## Index

```javascript
db.notifications.createIndex({
  studentId: 1,
  isRead: 1,
  createdAt: -1
})
```
