# 🧪 Test Plan & Test Cases  
**Project:** URL Shortener with Custom Slugs & Click Analytics  

---

## 1. Introduction  
This document defines the testing strategy, scope, and test cases for the URL Shortener project. The goal is to ensure that the system meets functional and non-functional requirements, performs reliably under load, and delivers accurate analytics.  

---

## 2. Test Objectives  
- Verify correctness of URL shortening and redirection.  
- Validate custom slug creation and uniqueness.  
- Ensure click analytics are tracked accurately.  
- Confirm system performance under high traffic.  
- Validate security and input handling.  

---

## 3. Test Scope  
**In Scope:**  
- Functional testing (shortening, redirection, analytics).  
- API testing.  
- Database validation.  
- Performance and load testing.  
- Security testing (spam/malicious URL prevention).  

**Out of Scope (MVP):**  
- Authentication testing.  
- Mobile app testing.  
- Advanced analytics dashboard.  

---

## 4. Test Strategy  
- **Unit Testing:** Validate individual modules (URL service, redirection, analytics).  
- **Integration Testing:** Ensure modules interact correctly (service → repository → database).  
- **System Testing:** Validate end-to-end workflows.  
- **Performance Testing:** Measure latency and throughput under load.  
- **Security Testing:** Validate input sanitization and rate limiting.  

---

## 5. Test Environment  
- **Backend:** Java (Spring Boot)  
- **Database:** PostgreSQL  
- **Optional Cache:** Redis  
- **Tools:** JUnit, Postman, JMeter, Selenium (for UI if dashboard is added)  

---

## 6. Test Cases  

### 6.1 URL Shortening  
| ID | Test Case | Input | Expected Output |  
|----|-----------|-------|-----------------|  
| TC01 | Shorten valid URL | `https://example.com` | Short URL generated |  
| TC02 | Auto-generate slug | `https://example.com` | Unique slug created |  
| TC03 | Invalid URL format | `htp://bad-url` | Error `400 Bad Request` |  

### 6.2 Custom Slugs  
| ID | Test Case | Input | Expected Output |  
|----|-----------|-------|-----------------|  
| TC04 | Define custom slug | `https://example.com`, slug=`sale2026` | Short URL with slug |  
| TC05 | Duplicate slug | Slug already exists | Error `409 Conflict` |  

### 6.3 Redirection  
| ID | Test Case | Input | Expected Output |  
|----|-----------|-------|-----------------|  
| TC06 | Redirect valid slug | `short.ly/sale2026` | Redirect to original URL |  
| TC07 | Non-existent slug | `short.ly/unknown` | Error `404 Not Found` |  

### 6.4 Click Analytics  
| ID | Test Case | Input | Expected Output |  
|----|-----------|-------|-----------------|  
| TC08 | Track click count | Click short URL | Click count incremented |  
| TC09 | Track timestamp | Click short URL | Timestamp logged |  
| TC10 | Track metadata | Click short URL | IP & user agent stored |  

### 6.5 Performance  
| ID | Test Case | Input | Expected Output |  
|----|-----------|-------|-----------------|  
| TC11 | High traffic load | 10,000 requests/min | Latency < 200ms, system stable |  
| TC12 | Cache validation | Frequently accessed slug | Faster redirection via Redis |  

### 6.6 Security  
| ID | Test Case | Input | Expected Output |  
|----|-----------|-------|-----------------|  
| TC13 | Malicious URL | `javascript:alert('hack')` | Error `400 Bad Request` |  
| TC14 | Spam prevention | Multiple requests/sec | Rate limiting enforced |  

---

## 7. Exit Criteria  
- All critical test cases passed.  
- No high-severity defects remain.  
- Performance benchmarks achieved.  
- Security validations successful.  

---

## 8. Risks  
- High traffic may cause latency.  
- Database growth may affect performance.  
- Spam/malicious links may bypass validation.  

---

## 9. Approval  
- **Prepared By:** QA Team  
- **Reviewed By:** Test Lead  
- **Approved By:** Project Sponsor  
