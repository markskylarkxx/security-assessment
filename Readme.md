Security Core Library & Sample Application 
Project Overview
A modular Spring Boot security solution consisting of a reusable security starter library (core-security-starter) and a sample application demonstrating its usage.

Architecture
core-security-starter: Reusable Spring Boot starter providing JWT-based authentication, authorization, and security utilities

sample-application: Demonstration application consuming the security starter


Prerequisites
Java 17 or later
Maven 3.8+
Git

Building the Project
1. Clone and Build All Modules
   bash
# Clone the repository
git clone <repository-url>
cd security-assessment

# Build all modules (core library first, then sample app)
mvn clean install

2. Build Individual Modules
# Build core-security-starter
cd core-security-starter
mvn clean install

# Build sample-application
cd ../sample-application
mvn clean package

Running the Application
1. Run the Sample Application
# From the sample-application directory
mvn spring-boot:run

# Or using the packaged JAR
java -jar target/sample-application-0.0.1-SNAPSHOT.jar

The application will start on http://localhost:8080

2. Default Users
   The application initializes with two users:

Admin User: admin / admin123

Regular User: user / user123

API Endpoints

Authentication
1. Login - Obtain JWT Token
   curl -X POST http://localhost:8080/api/auth/login \
   -H "Content-Type: application/json" \
   -d '{
   "username": "user",
   "password": "user123"
   }'
   Successful Response (200 OK):

{
"token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
"username": "user",
"message": "Login successful"
}

Error Response (401 Unauthorized):

{
"timestamp": "2024-01-15T10:30:00Z",
"status": 401,
"error": "Unauthorized",
"message": "Invalid username or password",
"path": "/api/auth/login"
}

Public Endpoints
2. Health Check (Public)
   curl http://localhost:8080/api/public/health
   Response:

"Service is healthy"


Authenticated Endpoints
3. Get Current User Profile
   curl http://localhost:8080/api/user/me \
   -H "Authorization: Bearer YOUR_JWT_TOKEN_HERE"
   Response:

"Hello, user! This is your profile."

4. Get User Details
   curl http://localhost:8080/api/user/details \
   -H "Authorization: Bearer YOUR_JWT_TOKEN_HERE"
   Response:

{
"username": "user",
"authorities": [
{
"authority": "ROLE_USER"
}
],
"password": null,
"enabled": true,
"accountNonExpired": true,
"credentialsNonExpired": true,
"accountNonLocked": true
}

Admin-Only Endpoints
5. List All Users (Requires ROLE_ADMIN)

curl http://localhost:8080/api/admin/users \
-H "Authorization: Bearer ADMIN_JWT_TOKEN_HERE"

Response:

[
{
"id": 1,
"username": "admin",
"password": "********",
"email": "admin@example.com",
"role": "ROLE_ADMIN"
},
{
"id": 2,
"username": "user",
"password": "********",
"email": "user@example.com",
"role": "ROLE_USER"
}
]

Error Response (403 Forbidden) for non-admin users:

{
"timestamp": "2024-01-15T10:35:00Z",
"status": 403,
"error": "Forbidden",
"message": "Access denied",
"path": "/api/admin/users"
}

6. Create User (Requires ROLE_ADMIN)

curl -X POST http://localhost:8080/api/admin/users \
-H "Authorization: Bearer ADMIN_JWT_TOKEN_HERE" \
-H "Content-Type: application/json" \
-d '{
"username": "newuser",
"password": "newpass123",
"email": "newuser@example.com",
"role": "ROLE_USER"
}'




Complete Workflow Example
Step 1: Login as Regular User
bash
# Login and save token to variable
TOKEN=$(curl -s -X POST http://localhost:8080/api/auth/login \
-H "Content-Type: application/json" \
-d '{"username":"user","password":"user123"}' \
| jq -r '.token')

echo "Token: $TOKEN"
Step 2: Access User Profile
bash
curl http://localhost:8080/api/user/me \
-H "Authorization: Bearer $TOKEN"
Step 3: Try Admin Endpoint (Will Fail)
bash
curl -v http://localhost:8080/api/admin/users \
-H "Authorization: Bearer $TOKEN"
# Returns 403 Forbidden
Step 4: Login as Admin
bash
ADMIN_TOKEN=$(curl -s -X POST http://localhost:8080/api/auth/login \
-H "Content-Type: application/json" \
-d '{"username":"admin","password":"admin123"}' \
| jq -r '.token')
Step 5: Successfully Access Admin Endpoint
bash
curl http://localhost:8080/api/admin/users \
-H "Authorization: Bearer $ADMIN_TOKEN" \
| jq


Environment Variables
export JWT_SECRET=your-production-secret-key
export JWT_EXPIRATION=86400000  # 24 hours



Design Decisions & Trade-offs
1. Multi-Module Architecture
   Why? To separate reusable security logic from the demo application.
   Trade-off: More complex build setup vs. maximum reusability.

2. JWT over Sessions
   Why? Stateless authentication scales horizontally without server-side session storage.
   Trade-off: Cannot forcibly revoke tokens vs. excellent scalability.

3. Spring Boot Auto-Configuration
   Why? Consumers get security setup with zero configuration (plug-and-play).
   Trade-off: "Magic" vs. convenience and rapid adoption.

4. BCrypt Password Hashing
   Why? Industry standard with built-in salting and adaptive resistance to brute-force.
   Trade-off: Slower than other algorithms (intentional security feature).

5. H2 In-Memory Database
   Why? Zero setup for evaluators; application runs immediately.
   Trade-off: Not production-ready vs. instant demonstration capability.

6. Method-Level Security (@PreAuthorize)
   Why? Fine-grained access control at the service/controller level.
   Trade-off: Annotation clutter vs. declarative security clarity.

7. JWT Claims Structure
   Why? Include userId, username, roles, expiry - minimal but complete.
   Trade-off: Larger token size vs. reduced database lookups.

8. Global Exception Handling (@RestControllerAdvice)
   Why? Centralized, consistent error responses for 401/403.
   Trade-off: Generic error messages vs. consistent API contract.

9. OncePerRequestFilter for JWT Validation
   Why? Guarantees single execution per request in filter chain.
   Trade-off: Slight overhead vs. predictable behavior.

10. Configuration Properties (@ConfigurationProperties)
    Why? Externalized JWT settings (secret, expiry) for different environments.
    Trade-off: More boilerplate vs. flexible deployment configuration.
