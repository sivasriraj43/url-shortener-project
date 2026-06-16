# 📝 Software Requirement Specification (SRS)  
**Project:** URL Shortener with Custom Slugs & Click Analytics  

---

## 1. Introduction  
### 1.1 Purpose  
The purpose of this document is to define the software requirements for the URL Shortener system. It provides detailed functional and non-functional requirements to guide design, development, testing, and deployment.  

### 1.2 Scope  
The system will:  
- Convert long URLs into short, shareable links.  
- Support custom slugs for branding.  
- Redirect users efficiently to original URLs.  
- Track click analytics (count, timestamp, metadata).  
- Provide APIs for integration and optional analytics dashboard.  

### 1.3 Definitions  
- **Slug:** Custom alias for shortened URL.  
- **Click Event:** Record of a user accessing a short URL.  
- **Analytics:** Data collected about link usage.  

---

## 2. Overall Description  
### 2.1 Product Perspective  
The system is a standalone web service accessible via APIs and optional dashboard. It integrates with applications, websites, and marketing platforms.  

### 2.2 Product Features  
- URL shortening  
- Custom slug creation  
- Redirection service  
- Click analytics tracking  
- Reporting APIs  

### 2.3 User Classes  
- **Developers:** Integrate short links into apps.  
- **Marketers:** Track campaign performance.  
- **Businesses:** Use branded slugs for identity.  
- **General Users:** Share links easily.  

### 2.4 Operating Environment  
- Backend: Java (Spring Boot)  
- Database: PostgreSQL  
- Optional caching: Redis  
- RESTful APIs  

---

## 3. Functional Requirements  
### 3.1 URL Shortening  
- Input: Long URL  
- Output: Short URL with auto-generated slug  
- Validation: Ensure valid URL format  

### 3.2 Custom Slugs  
- Input: User-defined slug  
- Validation: Check uniqueness  
- Output: Short URL with custom slug  

### 3.3 Redirection  
- Input: Short URL  
- Process: Resolve slug → original URL  
- Output: Redirect user with minimal latency  

### 3.4 Click Analytics  
- Track: Click count, timestamp  
- Optional: IP address, user agent  
- Store in Click Event Table  

### 3.5 Reporting APIs  
- Provide aggregated statistics  
- Support integration with external dashboards  

---

## 4. Non-Functional Requirements  
- **Performance:** Short URL generation < 200ms, redirection < 100ms.  
- **Scalability:** Handle millions of requests/day.  
- **Reliability:** 99.9% uptime.  
- **Security:** Prevent spam/malicious links.  
- **Maintainability:** Modular design for future enhancements.  

---

## 5. System Models  
### 5.1 High-Level Architecture  
Client (Browser / API)
↓
Spring Boot Application
↓
Service Layer
↓
Repository Layer
↓
PostgreSQL Database



### 5.2 Data Entities  
**URL Table**  
- id (UUID / Long)  
- original_url  
- short_slug  
- created_at  
- expiry_date (optional)  

**Click Event Table**  
- id  
- url_id  
- clicked_at  
- ip_address (optional)  
- user_agent (optional)  

---

## 6. Constraints  
- Slug uniqueness enforced.  
- Database must scale with growing click logs.  
- Low latency critical for redirects.  

---

## 7. Assumptions  
- Users provide valid URLs.  
- MVP runs on single backend instance.  
- Analytics are basic (no real-time dashboard initially).  

---

## 8. Future Enhancements  
- User authentication & accounts.  
- QR code generation.  
- Custom domain support.  
- Advanced analytics dashboard.  
- Redis caching for faster redirects.  
- Kafka-based event streaming for clicks.  

---

## 9. Approval  
- **Prepared By:** Project Team  
- **Reviewed By:** Software Architect  
- **Approved By:** Project Sponsor  
