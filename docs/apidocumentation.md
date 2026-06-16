# 📚 API Documentation

# Project: URL Shortener with Custom Slugs & Click Analytics

---

# Document Information

| Field         | Value             |
| ------------- | ----------------- |
| Project Name  | URL Shortener     |
| Version       | 1.0               |
| Document Type | API Documentation |
| Protocol      | REST              |
| Content Type  | application/json  |
| Prepared By   | Development Team  |
| Reviewed By   | API Architect     |
| Approved By   | Project Sponsor   |

---

# 1. Introduction

## 1.1 Purpose

This document defines the REST API specifications for the URL Shortener System.

The APIs allow clients to:

* Create short URLs
* Redirect users using short URLs
* Track click analytics
* Monitor service health

---

## 1.2 API Standards

### Protocol

```text id="39xvwo"
HTTPS
```

### Data Format

```text id="s4n9do"
JSON
```

### Character Encoding

```text id="4e57vq"
UTF-8
```

### API Style

```text id="a0pb1r"
RESTful API
```

---

# 2. Base URL

## Production

```text id="8fnp0n"
https://api.shortener.com/v1
```

## Local Development

```text id="vkv7tx"
http://localhost:8080/api/v1
```

---

# 3. Authentication

## MVP Version

No authentication required.

All endpoints are publicly accessible.

---

## Future Version

Authentication will be implemented using:

* JWT Authentication
* OAuth 2.0
* API Keys

Example:

```http id="ijjl9x"
Authorization: Bearer <token>
```

---

# 4. API Endpoints

---

# 4.1 Create Short URL

## Endpoint

```http id="o4jofj"
POST /shorten
```

## Description

Creates a shortened URL from a long URL.

---

## Request Headers

```http id="1zn40e"
Content-Type: application/json
```

---

## Request Body

```json id="n7uqtw"
{
  "originalUrl": "https://example.com/long-url",
  "customSlug": "sale2026"
}
```

### Field Definitions

| Field       | Type   | Required | Description      |
| ----------- | ------ | -------- | ---------------- |
| originalUrl | String | Yes      | Original URL     |
| customSlug  | String | No       | Custom URL alias |

---

## Success Response

### Status Code

```http id="cij6hf"
201 Created
```

### Response Body

```json id="r60nv8"
{
  "id": 1,
  "shortUrl": "https://short.ly/sale2026",
  "slug": "sale2026",
  "createdAt": "2026-06-15T18:45:00"
}
```

---

## Error Responses

### Invalid URL

```http id="xw9gdi"
400 Bad Request
```

```json id="8h7kz0"
{
  "error": "Invalid URL format"
}
```

---

### Slug Already Exists

```http id="jjrjxr"
409 Conflict
```

```json id="1xl0wo"
{
  "error": "Slug already exists"
}
```

---

# 4.2 Redirect URL

## Endpoint

```http id="b2jx0k"
GET /{slug}
```

---

## Description

Redirects users to the original URL associated with the slug.

---

## Example Request

```http id="75o7ku"
GET /sale2026
```

---

## Success Response

```http id="kj0vjd"
302 Found
```

Headers:

```http id="8tl0i2"
Location: https://example.com/long-url
```

---

## Error Response

### Slug Not Found

```http id="z1bzhf"
404 Not Found
```

```json id="s0zjlwm"
{
  "error": "Slug not found"
}
```

---

# 4.3 Get Analytics

## Endpoint

```http id="p7k6te"
GET /analytics/{slug}
```

---

## Description

Returns analytics data for the specified shortened URL.

---

## Example Request

```http id="s2en08"
GET /analytics/sale2026
```

---

## Success Response

### Status Code

```http id="zvlgz7"
200 OK
```

### Response Body

```json id="3ljws4"
{
  "slug": "sale2026",
  "clickCount": 120,
  "uniqueUsers": 95,
  "lastClicked": "2026-06-15T18:45:00",
  "metadata": [
    {
      "ipAddress": "192.168.1.10",
      "userAgent": "Mozilla/5.0",
      "clickedAt": "2026-06-15T18:45:00"
    }
  ]
}
```

---

## Response Fields

| Field       | Type      | Description         |
| ----------- | --------- | ------------------- |
| slug        | String    | URL identifier      |
| clickCount  | Integer   | Total clicks        |
| uniqueUsers | Integer   | Unique visitors     |
| lastClicked | Timestamp | Latest click        |
| metadata    | Array     | Click event details |

---

## Error Response

### Slug Not Found

```http id="rzb53o"
404 Not Found
```

```json id="m94tob"
{
  "error": "Slug not found"
}
```

---

# 4.4 Health Check

## Endpoint

```http id="vxm9l6"
GET /health
```

---

## Description

Verifies service availability.

Used by:

* Load Balancers
* Monitoring Systems
* Kubernetes Readiness Checks

---

## Success Response

```http id="rwjlwm"
200 OK
```

```json id="yb96yh"
{
  "status": "UP",
  "timestamp": "2026-06-15T18:45:00"
}
```

---

# 5. Data Models

---

# 5.1 URL Object

```json id="yznt3i"
{
  "id": 1,
  "originalUrl": "https://example.com/long-url",
  "shortSlug": "sale2026",
  "createdAt": "2026-06-15T18:45:00",
  "expiryDate": null
}
```

---

## Attributes

| Field       | Type      | Description       |
| ----------- | --------- | ----------------- |
| id          | Long      | Unique Identifier |
| originalUrl | String    | Destination URL   |
| shortSlug   | String    | Short URL alias   |
| createdAt   | Timestamp | Creation time     |
| expiryDate  | Timestamp | Expiration time   |

---

# 5.2 Click Event Object

```json id="fyvqz7"
{
  "id": 101,
  "urlId": 1,
  "clickedAt": "2026-06-15T18:45:00",
  "ipAddress": "192.168.1.10",
  "userAgent": "Mozilla/5.0"
}
```

---

## Attributes

| Field     | Type      | Description         |
| --------- | --------- | ------------------- |
| id        | Long      | Event Identifier    |
| urlId     | Long      | URL Reference       |
| clickedAt | Timestamp | Click Time          |
| ipAddress | String    | User IP             |
| userAgent | String    | Browser Information |

---

# 6. Error Handling

## Standard Error Format

```json id="p7k8lx"
{
  "timestamp": "2026-06-15T18:45:00",
  "status": 404,
  "error": "Slug not found",
  "path": "/analytics/sale2026"
}
```

---

## Error Codes

| HTTP Code | Description           |
| --------- | --------------------- |
| 200       | Success               |
| 201       | Resource Created      |
| 302       | Redirect              |
| 400       | Invalid Request       |
| 404       | Resource Not Found    |
| 409       | Conflict              |
| 429       | Too Many Requests     |
| 500       | Internal Server Error |

---

# 7. Rate Limiting (Future Enhancement)

## Policy

```text id="0lk0bk"
100 Requests Per Minute
```

per IP Address.

---

## Exceeded Limit Response

```http id="06vzfh"
429 Too Many Requests
```

```json id="24p9jy"
{
  "error": "Rate limit exceeded"
}
```

---

# 8. API Usage Examples

---

## Create URL

### cURL

```bash id="hvahdl"
curl --request POST \
--url http://localhost:8080/api/v1/shorten \
--header "Content-Type: application/json" \
--data '{
    "originalUrl":"https://example.com",
    "customSlug":"sale2026"
}'
```

---

## Fetch Analytics

### cURL

```bash id="ybsmz8"
curl --request GET \
http://localhost:8080/api/v1/analytics/sale2026
```

---

## Redirect

### Browser

```text id="u4jhyx"
http://localhost:8080/sale2026
```

---

# 9. API Versioning Strategy

Current Version:

```text id="2xgmyq"
v1
```

Example:

```text id="jlwm5v"
https://api.shortener.com/v1/shorten
```

Future Versions:

```text id="f6gbvb"
https://api.shortener.com/v2/shorten
```

---

# 10. Approval

| Role        | Responsibility   |
| ----------- | ---------------- |
| Prepared By | Development Team |
| Reviewed By | API Architect    |
| Approved By | Project Sponsor  |

---

# Conclusion

This API provides a simple, scalable, and RESTful interface for URL shortening, redirection, and analytics tracking. The design supports future enhancements such as authentication, rate limiting, custom domains, QR code generation, and real-time analytics while maintaining backward compatibility through API versioning.
