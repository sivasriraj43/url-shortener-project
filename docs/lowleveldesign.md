# ⚙️ Low-Level Design (LLD)

# Project: URL Shortener with Custom Slugs & Click Analytics

---

# Document Information

| Field            | Value                         |
| ---------------- | ----------------------------- |
| Project Name     | URL Shortener                 |
| Version          | 1.0                           |
| Document Type    | Low-Level Design (LLD)        |
| Technology Stack | Java, Spring Boot, PostgreSQL |
| Prepared By      | Development Team              |
| Reviewed By      | Technical Lead                |
| Approved By      | Project Sponsor               |

---

# 1. Introduction

## 1.1 Purpose

This document describes the detailed technical design of the URL Shortener system.

The system enables users to:

* Convert long URLs into short URLs.
* Create custom slugs.
* Redirect users to original URLs.
* Track click analytics.
* Generate reports and statistics.

This document serves as a blueprint for developers, testers, and architects during implementation.

---

## 1.2 Scope

The system will provide:

* URL shortening
* Custom slug support
* URL redirection
* Click tracking
* Analytics reporting

---

## 1.3 Objectives

The primary objectives are:

* Reduce URL length.
* Improve URL sharing experience.
* Track user engagement.
* Provide analytics for business insights.

---

# 2. System Architecture

## High-Level Architecture

```text
+------------------+
|     Client       |
+--------+---------+
         |
         v
+------------------+
|  Spring Boot API |
+--------+---------+
         |
         +----------------+
         |                |
         v                v
+---------------+  +---------------+
| URL Service   |  | Analytics     |
|               |  | Service       |
+-------+-------+  +-------+-------+
        |                  |
        +--------+---------+
                 |
                 v
        +----------------+
        | PostgreSQL DB  |
        +----------------+
```

---

# 3. Detailed Module Design

---

## 3.1 URL Management Module

### Responsibilities

* Accept long URLs.
* Generate unique slugs.
* Validate custom slugs.
* Store URL mappings.
* Retrieve URL information.

### Class Diagram

```java
public class Url {

    private Long id;

    private String originalUrl;

    private String shortSlug;

    private LocalDateTime createdAt;

    private LocalDateTime expiryDate;
}
```

### Service Class

```java
public interface UrlService {

    Url createShortUrl(
        String originalUrl,
        String customSlug
    );

    Url getUrlBySlug(
        String slug
    );

    boolean validateSlug(
        String slug
    );
}
```

### Business Rules

#### Auto Generated Slug

If custom slug is not provided:

```text
Generate Base62 encoded slug
```

Example:

```text
ID = 125

Base62 = cb
```

Generated URL:

```text
http://short.ly/cb
```

---

#### Custom Slug Validation

Rules:

* Minimum 3 characters
* Maximum 50 characters
* Only letters, numbers and hyphen allowed

Valid:

```text
summer-sale
jobs2026
```

Invalid:

```text
@sale
sale!
```

---

## 3.2 Redirection Module

### Responsibilities

* Resolve short slug.
* Redirect user.
* Log click event.

### Service Class

```java
public interface RedirectionService {

    String resolveSlug(
        String slug
    );

    void logClickEvent(
        String slug,
        String ipAddress,
        String userAgent
    );
}
```

### Workflow

```text
Request URL
      |
      v
Find Slug
      |
      v
Exists?
  |
  +---- No ----> 404
  |
 Yes
  |
  v
Log Event
  |
  v
Redirect User
```

---

## 3.3 Analytics Module

### Responsibilities

* Store click events.
* Aggregate statistics.
* Generate reports.

### Click Event Entity

```java
public class ClickEvent {

    private Long id;

    private Long urlId;

    private LocalDateTime clickedAt;

    private String ipAddress;

    private String userAgent;
}
```

### Analytics Service

```java
public interface AnalyticsService {

    int getClickCount(
        Long urlId
    );

    List<ClickEvent> getClickEvents(
        Long urlId
    );

    Map<String,Object> getAggregatedStats(
        Long urlId
    );
}
```

### Metrics

System calculates:

* Total Clicks
* Last Clicked Time
* Unique Visitors
* Browser Distribution
* Daily Click Count

---

# 4. Database Design

---

## 4.1 ER Diagram

```text
+-------------------+
|       URLS        |
+-------------------+
| id (PK)           |
| original_url      |
| short_slug        |
| created_at        |
| expiry_date       |
+-------------------+
          |
          |
          | 1
          |
          | N
          |
+-------------------+
|   CLICK_EVENTS    |
+-------------------+
| id (PK)           |
| url_id (FK)       |
| clicked_at        |
| ip_address        |
| user_agent        |
+-------------------+
```

---

## 4.2 URLs Table

```sql
CREATE TABLE urls (

    id SERIAL PRIMARY KEY,

    original_url TEXT NOT NULL,

    short_slug VARCHAR(50)
    UNIQUE NOT NULL,

    created_at TIMESTAMP
    DEFAULT CURRENT_TIMESTAMP,

    expiry_date TIMESTAMP NULL
);
```

### Indexes

```sql
CREATE UNIQUE INDEX idx_slug
ON urls(short_slug);
```

---

## 4.3 Click Events Table

```sql
CREATE TABLE click_events (

    id SERIAL PRIMARY KEY,

    url_id INT REFERENCES urls(id),

    clicked_at TIMESTAMP
    DEFAULT CURRENT_TIMESTAMP,

    ip_address VARCHAR(100),

    user_agent TEXT
);
```

### Performance Index

```sql
CREATE INDEX idx_url_clicks
ON click_events(url_id);
```

---

# 5. API Design

---

## 5.1 Create Short URL

### Endpoint

```http
POST /api/shorten
```

### Request

```json
{
  "originalUrl":
  "https://example.com",

  "customSlug":
  "sale2026"
}
```

### Success Response

```json
{
  "id": 101,
  "shortUrl":
  "http://short.ly/sale2026",

  "createdAt":
  "2026-06-15T10:30:00"
}
```

### Status Codes

| Code | Meaning     |
| ---- | ----------- |
| 201  | Created     |
| 400  | Invalid URL |
| 409  | Slug Exists |

---

## 5.2 Redirect URL

### Endpoint

```http
GET /{slug}
```

### Example

```http
GET /sale2026
```

### Response

```http
302 FOUND

Location:
https://example.com
```

### Status Codes

| Code | Meaning   |
| ---- | --------- |
| 302  | Redirect  |
| 404  | Not Found |

---

## 5.3 Analytics API

### Endpoint

```http
GET /api/analytics/{slug}
```

### Response

```json
{
  "clickCount": 120,
  "uniqueUsers": 95,
  "lastClicked":
  "2026-06-15T18:45:00"
}
```

---

# 6. Workflow Details

---

## 6.1 URL Shortening Workflow

```text
User
 |
 v
Submit URL
 |
 v
Validate URL
 |
 v
Custom Slug?
 |
 +---- Yes
 |        |
 |        v
 | Validate Slug
 |
 +---- No
          |
          v
Generate Slug
 |
 v
Save Mapping
 |
 v
Return Short URL
```

---

## 6.2 Redirection Workflow

```text
User Clicks URL
        |
        v
Resolve Slug
        |
        v
Find Original URL
        |
        v
Store Click Event
        |
        v
Redirect User
```

---

## 6.3 Analytics Workflow

```text
Analytics Request
        |
        v
Fetch Click Events
        |
        v
Aggregate Metrics
        |
        v
Return Statistics
```

---

# 7. Error Handling

| Scenario       | HTTP Status |
| -------------- | ----------- |
| Invalid URL    | 400         |
| Slug Exists    | 409         |
| Slug Not Found | 404         |
| Expired URL    | 410         |
| Database Error | 500         |

---

## Sample Error Response

```json
{
  "timestamp":
  "2026-06-15T19:00:00",

  "status": 404,

  "message":
  "Slug not found"
}
```

---

# 8. Security Design

## URL Validation

Validate:

* Protocol
* Domain
* URL length

Allowed:

```text
https://example.com
```

Blocked:

```text
javascript:alert(1)
```

---

## HTTPS

All traffic must use:

```text
HTTPS
```

---

## Rate Limiting

Prevent abuse:

```text
100 Requests / Minute
```

per IP.

---

## SQL Injection Protection

Use:

```java
Spring Data JPA
Prepared Statements
```

---

## Input Sanitization

Protect against:

* XSS
* Injection attacks

---

# 9. Performance Optimization

## Database Indexing

Indexes:

```sql
short_slug
url_id
clicked_at
```

---

## Redis Cache

Cache frequently accessed URLs.

Flow:

```text
Request
   |
   v
Redis
   |
 Hit?
   |
Yes --> Redirect

No
 |
 v
Database
 |
 v
Cache Result
```

---

## Async Analytics

Future Design:

```text
Redirect
   |
   v
Kafka Topic
   |
   v
Analytics Consumer
   |
   v
Database
```

Benefits:

* Faster redirects
* Better scalability

---

# 10. Future Enhancements

## User Authentication

* Login
* Registration
* User Dashboard

---

## QR Code Generation

Generate QR codes for shortened URLs.

---

## Advanced Analytics

Provide:

* Geographic Reports
* Device Reports
* Browser Reports

---

## Custom Domains

Example:

```text
https://go.company.com/sale2026
```

---

## Kafka Event Streaming

Real-time click processing.

---

# 11. Testing Strategy

## Unit Testing

Test:

* URL validation
* Slug generation
* Analytics calculation

---

## Integration Testing

Test:

* Database connectivity
* API functionality

---

## Load Testing

Verify support for:

```text
10,000 Requests / Minute
```

---

# 12. Approval

| Role        | Name             |
| ----------- | ---------------- |
| Prepared By | Development Team |
| Reviewed By | Technical Lead   |
| Approved By | Project Sponsor  |

---

# Conclusion

The URL Shortener system provides a scalable and maintainable solution for shortening URLs, managing custom slugs, tracking click analytics, and generating reports. The architecture is designed to support future enhancements such as Redis caching, Kafka event streaming, authentication, QR code generation, and custom domains while maintaining high performance and reliability.
