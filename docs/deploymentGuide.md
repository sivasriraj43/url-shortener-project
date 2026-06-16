# 🚀 Deployment Guide

# Project: URL Shortener with Custom Slugs & Click Analytics

---

# Document Information

| Field            | Value                                   |
| ---------------- | --------------------------------------- |
| Project Name     | URL Shortener                           |
| Version          | 1.0                                     |
| Document Type    | Deployment Guide                        |
| Technology Stack | Java 17, Spring Boot, PostgreSQL, Redis |
| Prepared By      | DevOps Team                             |
| Reviewed By      | Technical Lead                          |
| Approved By      | Project Sponsor                         |

---

# 1. Introduction

## 1.1 Purpose

This document provides step-by-step instructions for deploying the URL Shortener application across various environments.

The guide covers:

* Local Development Deployment
* Docker Deployment
* Docker Compose Deployment
* Cloud Deployment
* CI/CD Pipeline Setup
* Monitoring and Logging
* Rollback Procedures

---

## 1.2 Deployment Objectives

The deployment process should ensure:

* Consistency across environments
* High availability
* Scalability
* Security
* Disaster recovery support

---

# 2. System Requirements

---

## 2.1 Software Requirements

| Component      | Version |
| -------------- | ------- |
| Java           | 17+     |
| Maven          | 3.8+    |
| Gradle         | 8+      |
| PostgreSQL     | 14+     |
| Redis          | 6+      |
| Docker         | 24+     |
| Docker Compose | 2+      |
| Git            | Latest  |

---

## 2.2 Hardware Requirements

### Development Environment

| Resource | Minimum |
| -------- | ------- |
| CPU      | 2 Core  |
| RAM      | 4 GB    |
| Disk     | 10 GB   |

---

### Production Environment

| Resource | Recommended |
| -------- | ----------- |
| CPU      | 4 Core      |
| RAM      | 8 GB        |
| Disk     | 50 GB SSD   |

---

# 3. Deployment Environments

---

## Development

Purpose:

* Local development
* Feature testing

Components:

* Spring Boot Application
* PostgreSQL
* Redis (Optional)

---

## Staging

Purpose:

* Integration testing
* UAT testing

Components:

* Production-like infrastructure
* Monitoring enabled

---

## Production

Purpose:

* Live traffic

Components:

* Multiple application instances
* Managed PostgreSQL
* Managed Redis
* Load Balancer
* Monitoring stack

---

# 4. Source Code Setup

---

## Clone Repository

```bash
git clone https://github.com/your-org/url-shortener.git

cd url-shortener
```

---

## Verify Branch

```bash
git branch
```

Example:

```text
main
develop
release/v1.0
```

---

# 5. Environment Configuration

---

## Create Environment File

Create:

```text
.env
```

File contents:

```env
DB_HOST=localhost
DB_PORT=5432
DB_NAME=url_shortener

DB_USER=admin
DB_PASSWORD=secret

REDIS_HOST=localhost
REDIS_PORT=6379

SERVER_PORT=8080

SPRING_PROFILES_ACTIVE=dev
```

---

## Spring Boot Configuration

File:

```text
src/main/resources/application.yml
```

```yaml
spring:
  datasource:
    url: jdbc:postgresql://${DB_HOST}:${DB_PORT}/${DB_NAME}
    username: ${DB_USER}
    password: ${DB_PASSWORD}

  jpa:
    hibernate:
      ddl-auto: update

server:
  port: ${SERVER_PORT}
```

---

# 6. Database Setup

---

## Create Database

Login to PostgreSQL:

```bash
psql -U postgres
```

Create database:

```sql
CREATE DATABASE url_shortener;
```

---

## Verify Database

```sql
\l
```

Expected:

```text
url_shortener
```

---

# 7. Build Application

---

## Maven Build

```bash
mvn clean install
```

Generated Artifact:

```text
target/url-shortener-0.0.1-SNAPSHOT.jar
```

---

## Gradle Build

```bash
./gradlew build
```

Generated Artifact:

```text
build/libs/url-shortener.jar
```

---

# 8. Run Application

---

## Local Execution

```bash
java -jar target/url-shortener-0.0.1-SNAPSHOT.jar
```

---

## Verify Application

Open:

```text
http://localhost:8080/health
```

Expected Response:

```json
{
  "status": "UP"
}
```

---

# 9. Docker Deployment

---

## Create Dockerfile

```dockerfile
FROM eclipse-temurin:17-jre

WORKDIR /app

COPY target/url-shortener.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","app.jar"]
```

---

## Build Docker Image

```bash
docker build -t url-shortener:1.0 .
```

---

## Verify Image

```bash
docker images
```

---

## Run Container

```bash
docker run \
-p 8080:8080 \
--env-file .env \
url-shortener:1.0
```

---

## Verify Container

```bash
docker ps
```

---

# 10. Docker Compose Deployment

---

## docker-compose.yml

```yaml
version: "3.8"

services:

  app:
    build: .

    container_name: url-shortener

    ports:
      - "8080:8080"

    env_file:
      - .env

    depends_on:
      - db
      - redis

  db:
    image: postgres:14

    container_name: postgres

    environment:
      POSTGRES_DB: url_shortener
      POSTGRES_USER: admin
      POSTGRES_PASSWORD: secret

    ports:
      - "5432:5432"

    volumes:
      - postgres_data:/var/lib/postgresql/data

  redis:
    image: redis:6

    container_name: redis

    ports:
      - "6379:6379"

volumes:
  postgres_data:
```

---

## Start Services

```bash
docker compose up -d
```

---

## View Logs

```bash
docker compose logs -f
```

---

## Stop Services

```bash
docker compose down
```

---

# 11. Production Deployment

---

## AWS Deployment Architecture

```text
Internet
    |
    v
Application Load Balancer
    |
    v
+--------------------+
| Spring Boot Nodes  |
|      (ECS)         |
+--------------------+
        |
        |
        v
+--------------------+
| PostgreSQL (RDS)   |
+--------------------+

        |
        v
+--------------------+
| Redis Elasticache  |
+--------------------+
```

---

## Recommended Services

### AWS

| Component  | Service           |
| ---------- | ----------------- |
| Compute    | ECS / EC2         |
| Database   | RDS PostgreSQL    |
| Cache      | Elasticache Redis |
| Storage    | S3                |
| Monitoring | CloudWatch        |

---

### Azure

| Component | Service           |
| --------- | ----------------- |
| Compute   | Azure App Service |
| Database  | Azure PostgreSQL  |
| Cache     | Azure Redis Cache |

---

### GCP

| Component | Service        |
| --------- | -------------- |
| Compute   | Compute Engine |
| Database  | Cloud SQL      |
| Cache     | Memorystore    |

---

# 12. CI/CD Pipeline

---

## Pipeline Flow

```text
Developer Push
      |
      v
GitHub
      |
      v
Build
      |
      v
Unit Tests
      |
      v
Docker Build
      |
      v
Deploy Staging
      |
      v
Integration Tests
      |
      v
Deploy Production
```

---

## GitHub Actions Example

```yaml
name: Build and Deploy

on:
  push:
    branches:
      - main

jobs:

  build:

    runs-on: ubuntu-latest

    steps:

      - uses: actions/checkout@v4

      - name: Setup Java
        uses: actions/setup-java@v4
        with:
          java-version: 17

      - name: Build
        run: mvn clean install
```

---

# 13. Load Balancing & Scaling

---

## NGINX Configuration

```text
Client
   |
   v
NGINX
   |
   +---- App Instance 1
   |
   +---- App Instance 2
   |
   +---- App Instance 3
```

---

## Scaling Strategy

### Horizontal Scaling

Increase:

```text
Application Instances
```

---

### Vertical Scaling

Increase:

```text
CPU
RAM
```

---

# 14. Monitoring & Logging

---

## Monitoring Stack

### Prometheus

Collect metrics:

* CPU Usage
* Memory Usage
* Request Count
* Response Time

---

### Grafana

Visualize:

* Traffic Trends
* Error Rates
* Performance Metrics

---

## Logging Stack

### ELK Stack

Components:

* Elasticsearch
* Logstash
* Kibana

---

## Spring Boot Logging

```yaml
logging:
  level:
    root: INFO
```

---

# 15. Backup Strategy

---

## Database Backup

Daily Backup:

```bash
pg_dump \
-U admin \
url_shortener \
> backup.sql
```

---

## Restore Backup

```bash
psql \
-U admin \
url_shortener \
< backup.sql
```

---

# 16. Rollback Strategy

---

## Docker Image Versioning

Tag images:

```bash
url-shortener:1.0
url-shortener:1.1
url-shortener:1.2
```

---

## Rollback Command

```bash
docker run url-shortener:1.0
```

---

## Database Migration Rollback

Use:

```text
Flyway
Liquibase
```

for controlled schema rollbacks.

---

# 17. Security Checklist

## Application Security

* HTTPS Enabled
* Secure Headers
* Input Validation
* SQL Injection Protection
* XSS Protection

---

## Infrastructure Security

* Firewall Rules
* Private Database Network
* IAM Roles
* Secret Management

---

## Secrets Management

Never store credentials in:

```text
application.yml
Git Repository
```

Use:

* AWS Secrets Manager
* Azure Key Vault
* GCP Secret Manager

---

# 18. Health Checks

---

## Liveness Endpoint

```http
GET /health
```

Response:

```json
{
  "status": "UP"
}
```

---

## Readiness Endpoint

```http
GET /actuator/health
```

---

# 19. Approval

| Role        | Responsibility  |
| ----------- | --------------- |
| Prepared By | DevOps Team     |
| Reviewed By | Technical Lead  |
| Approved By | Project Sponsor |

---

# Conclusion

This deployment guide provides a complete deployment strategy for the URL Shortener application across Development, Staging, and Production environments. The architecture supports scalability, fault tolerance, monitoring, automated deployments, and disaster recovery, making it suitable for enterprise-grade deployment on AWS, Azure, or GCP.
