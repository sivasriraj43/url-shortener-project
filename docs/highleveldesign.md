# 🏗️ High-Level Design (HLD)  
**Project:** URL Shortener with Custom Slugs & Click Analytics  

---

## 1. Introduction  
This document outlines the high-level architecture and design of the URL Shortener system. It defines the system components, interactions, and data flow to ensure scalability, reliability, and maintainability.  

---

## 2. System Architecture Overview  
The system follows a layered architecture with clear separation of concerns:  

Client (Browser / API)
↓
Spring Boot Application
↓
Service Layer
↓
Repository Layer
↓
PostgreSQL Database


Optional caching layer (Redis) can be integrated between the Service Layer and Repository Layer for performance optimization.  

---

## 3. Major Components  
### 3.1 Client Layer  
- Web interface or API client.  
- Allows users to shorten URLs, define custom slugs, and view analytics.  

### 3.2 Application Layer (Spring Boot)  
- Handles incoming requests.  
- Provides RESTful APIs.  
- Manages business logic for URL shortening, redirection, and analytics.  

### 3.3 Service Layer  
- **URL Management Service:** Generates short URLs, validates slugs.  
- **Redirection Service:** Resolves slugs and redirects to original URLs.  
- **Analytics Service:** Logs click events and aggregates statistics.  

### 3.4 Repository Layer  
- Interfaces with PostgreSQL database.  
- Manages persistence of URLs and click events.  

### 3.5 Database Layer (PostgreSQL)  
- Stores URL mappings and click analytics.  
- Ensures slug uniqueness with constraints.  

### 3.6 Optional Caching Layer (Redis)  
- Speeds up redirection by caching frequently accessed slugs.  
- Reduces database load during high traffic.  

---

## 4. Data Flow  
1. **URL Shortening:**  
   - User submits long URL.  
   - System generates short slug (auto or custom).  
   - Mapping stored in database.  

2. **Redirection:**  
   - User clicks short URL.  
   - System resolves slug → original URL.  
   - Redirects user with minimal latency.  
   - Logs click event in database.  

3. **Analytics:**  
   - Click events stored with timestamp, optional IP, and user agent.  
   - Aggregated statistics provided via API or dashboard.  

---

## 5. Key Design Decisions  
- **Slug Uniqueness:** Enforced at database level.  
- **Performance:** Redis caching for frequently accessed URLs.  
- **Scalability:** Stateless application layer, horizontal scaling supported.  
- **Security:** Input validation to prevent malicious URLs.  
- **Extensibility:** Modular design for future features (QR codes, custom domains, advanced analytics).  

---

## 6. Integration Points  
- REST APIs for external applications.  
- Optional dashboard for analytics visualization.  
- Future integration with authentication systems.  

---

## 7. High-Level Diagram  
+-------------------+        +-------------------+
|   Client Layer    | <----> |   API Gateway     |
+-------------------+        +-------------------+
|
v
+------------------------------------------------+
|           Spring Boot Application              |
|  +----------------+   +---------------------+  |
|  | URL Service    |   | Redirection Service |  |
|  +----------------+   +---------------------+  |
|  +----------------+   +---------------------+  |
|  | Analytics Svc  |   | Security/Validation |  |
|  +----------------+   +---------------------+  |
+------------------------------------------------+
|
v
+-------------------+        +-------------------+
|   Redis Cache     |        | PostgreSQL DB     |
+-------------------+        +-------------------+


---

## 8. Assumptions  
- MVP runs on a single backend instance.  
- Analytics are basic (no real-time dashboard initially).  
- Redis caching optional, not mandatory for MVP.  

---

## 9. Future Enhancements  
- Advanced analytics dashboard.  
- Kafka-based event streaming for click logs.  
- QR code generation.  
- Custom domain support.  
- Authentication & user accounts.  

---

## 10. Approval  
- **Prepared By:** Architecture Team  
- **Reviewed By:** Technical Lead  
- **Approved By:** Project Sponsor  
