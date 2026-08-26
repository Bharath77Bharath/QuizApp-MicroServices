# QuizApp - Microservices Architecture

A comprehensive microservices-based quiz application built with **Spring Boot 4.1.1**, **Spring Cloud 2025.x**, and **PostgreSQL**. This project demonstrates enterprise-grade microservices patterns including service discovery, inter-service communication, and API gateway routing.

---

## 📋 Table of Contents

- [Project Overview](#project-overview)
- [Microservices Architecture](#microservices-architecture)
- [Tech Stack](#tech-stack)
- [Folder Structure](#folder-structure)
- [Core Concepts](#core-concepts)
- [Installation & Setup](#installation--setup)
- [Running the Services](#running-the-services)
- [API Endpoints](#api-endpoints)
- [Database Configuration](#database-configuration)
- [Service Communication](#service-communication)
- [License](#license)

---

## 🎯 Project Overview

QuizApp is a distributed quiz application system that enables users to:
- Create and manage quizzes
- Store and retrieve quiz questions by category
- Submit quiz responses and calculate scores
- Leverage microservices for scalability and maintainability

The architecture emphasizes **loose coupling**, **high cohesion**, and **independent deployability** through a service-oriented design.

---

## 🏗️ Microservices Architecture

### Architecture Diagram

```
┌─────────────────────────────────────────────────────────────┐
│                        Client / Frontend                     │
└────────────────────────┬────────────────────────────────────┘
                         │
                         ▼
           ┌─────────────────────────────┐
           │    API Gateway (8080)        │
           │  Spring Cloud Gateway WebMVC│
           └────────┬──────────────┬─────┘
                    │              │
        ┌───────────▼──┐    ┌──────▼────────────┐
        │   Quiz        │    │   Question        │
        │   Service     │    │   Service         │
        │   (8090)      │────┤   (8070)          │
        │               │    │                   │
        │ (OpenFeign)   │    │ (Eureka Client)   │
        └───────┬───────┘    └──────┬────────────┘
                │                   │
        ┌───────▼───────────────────▼──────┐
        │   Service Registry (Eureka)       │
        │   Port: 8761                      │
        │   Service Discovery & Registration
        └───────────────────────────────────┘
                         │
           ┌─────────────▼─────────────┐
           │   PostgreSQL Database      │
           │   Quiz + Question Tables   │
           └────────────────────────────┘
```

### Service Descriptions

| Service | Port | Purpose | Key Technologies |
|---------|------|---------|------------------|
| **Api-Gateway** | 8080 | Central entry point, routes requests to microservices | Spring Cloud Gateway WebMVC, Eureka Client |
| **Question-Service** | 8070 | Manages questions, categories, and scoring logic | Spring Data JPA, PostgreSQL, Eureka Client |
| **Quiz-Service** | 8090 | Manages quiz creation, retrieval, and submission | OpenFeign, Eureka Client, inter-service communication |
| **Service-Registry** | 8761 | Service discovery and registration | Netflix Eureka Server |

---

## 🛠️ Tech Stack

### Framework & Runtime
- **Java**: 21
- **Spring Boot**: 4.1.1 (Latest)
- **Spring Cloud**: 2025.x (Greenwich Release)

### Core Dependencies

#### All Services
- **Spring Boot Starter WebMVC**: REST API support
- **Spring Data JPA**: ORM and database abstraction
- **Spring Cloud Starter Netflix Eureka Client**: Service discovery
- **Lombok**: Reduce boilerplate code (getters, setters, constructors)

#### Database
- **PostgreSQL**: Relational database driver

#### Service-to-Service Communication
- **Spring Cloud Starter OpenFeign**: Declarative REST client (used by Quiz-Service to call Question-Service)
- **Spring Cloud Gateway Server WebMVC**: API Gateway for routing (Api-Gateway)

#### Service Discovery
- **Netflix Eureka Server**: Service registry (Service-Registry)

#### Testing
- **Spring Boot Starter Test**: Unit and integration testing

### Build Tools
- **Maven**: Dependency management and build automation

---

## 📂 Folder Structure

```
QuizApp - Microservices/
│
├── Api-Gateway/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/QuizApp/Api_Gateway/
│   │   │   │   └── ApiGatewayApplication.java
│   │   │   └── resources/
│   │   │       └── application.properties (Gateway routing config)
│   │   └── test/
│   ├── pom.xml
│   └── mvnw / mvnw.cmd (Maven wrapper)
│
├── Question-Service/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/QuizApp/Question_Service/
│   │   │   │   ├── Controller/
│   │   │   │   │   └── QuestionController.java (REST endpoints)
│   │   │   │   ├── Service/
│   │   │   │   │   └── QuestionService.java (Business logic)
│   │   │   │   ├── Entity/
│   │   │   │   │   └── Question.java (JPA entity)
│   │   │   │   ├── Repository/
│   │   │   │   │   └── QuestionRepository.java (Data access)
│   │   │   │   ├── Dto/
│   │   │   │   │   ├── QuizQuestionsDto.java
│   │   │   │   │   ├── QuizSubmitRequestDto.java
│   │   │   │   │   └── ErrorResponseDto.java
│   │   │   │   ├── Exception/
│   │   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   │   ├── ResourceNotFoundException.java
│   │   │   │   │   └── ApiException.java
│   │   │   │   └── QuestionServiceApplication.java
│   │   │   └── resources/
│   │   │       └── application.properties (DB & Eureka config)
│   │   └── test/
│   ├── pom.xml
│   └── mvnw / mvnw.cmd
│
├── Quiz-Service/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/QuizApp/Quiz_Service/
│   │   │   │   ├── Controller/
│   │   │   │   │   └── QuizController.java (REST endpoints)
│   │   │   │   ├── Service/
│   │   │   │   │   └── QuizService.java (Business logic)
│   │   │   │   ├── Feign/
│   │   │   │   │   └── QuizInterface.java (OpenFeign client)
│   │   │   │   ├── Entity/
│   │   │   │   │   └── Quiz.java (JPA entity)
│   │   │   │   ├── Repository/
│   │   │   │   │   └── QuizRepository.java (Data access)
│   │   │   │   ├── Dto/
│   │   │   │   │   ├── QuizQuestionsDto.java
│   │   │   │   │   ├── QuizSubmitRequestDto.java
│   │   │   │   │   └── ErrorResponseDto.java
│   │   │   │   ├── Exception/
│   │   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   │   ├── ResourceNotFoundException.java
│   │   │   │   │   └── ApiException.java
│   │   │   │   └── QuizServiceApplication.java
│   │   │   └── resources/
│   │   │       └── application.properties (DB & Eureka config)
│   │   └── test/
│   ├── pom.xml
│   └── mvnw / mvnw.cmd
│
├── Service-Registry/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/QuizApp/Service_Registry/
│   │   │   │   └── ServiceRegistryApplication.java
│   │   │   └── resources/
│   │   │       └── application.properties (Eureka server config)
│   │   └── test/
│   ├── pom.xml
│   └── mvnw / mvnw.cmd
│
└── README.md (This file)
```

### Key Directory Explanations

- **Controller**: Handles incoming HTTP requests and routes to services
- **Service**: Contains business logic and domain operations
- **Entity**: JPA entities representing database tables
- **Repository**: Spring Data JPA repositories for database operations
- **Dto**: Data Transfer Objects for request/response payloads
- **Exception**: Custom exceptions and global exception handlers
- **Feign**: OpenFeign clients for inter-service communication

---

## 💡 Core Concepts & Patterns Used

### 1. **Microservices Architecture**
   - **Definition**: Breaking down a monolithic application into small, independent, loosely-coupled services
   - **Benefit**: Each service can be deployed, scaled, and updated independently
   - **Implementation**: Three independent services (Question, Quiz, Gateway) with different responsibilities

### 2. **Service Discovery (Netflix Eureka)**
   - **Pattern**: Dynamic registration and discovery of services at runtime
   - **How it works**:
     - Each microservice registers itself with Eureka Server on startup
     - Services query Eureka to find other services' locations
     - Automatic health checks and removal of unhealthy instances
   - **Configuration**:
     ```properties
     eureka.client.service-url.defaultZone=http://localhost:8761/eureka/
     ```

### 3. **API Gateway Pattern**
   - **Purpose**: Single entry point for client requests, routes to appropriate microservices
   - **Routing Configuration**:
     ```properties
     /quiz/** → QUIZ-SERVICE (8090)
     /question/** → QUESTION-SERVICE (8070)
     ```
   - **Benefits**: 
     - Centralized request handling
     - Load balancing via `lb://SERVICE-NAME`
     - Decouples clients from service locations

### 4. **Inter-Service Communication (OpenFeign)**
   - **Use Case**: Quiz-Service needs to call Question-Service
   - **Technology**: OpenFeign (Declarative HTTP client)
   - **Advantages**: 
     - Seamless Eureka integration
     - Automatic load balancing
     - Simplified REST client code
   - **Example**:
     ```java
     @FeignClient(name = "QUESTION-SERVICE")
     public interface QuizInterface {
         @PostMapping("/question/getQuestions")
         List<QuizQuestionsDto> getQuestionsById(@RequestBody List<Integer> ids);
     }
     ```

### 5. **Data Persistence (Spring Data JPA)**
   - **ORM Framework**: Hibernate (abstracted via Spring Data JPA)
   - **Database**: PostgreSQL
   - **Feature**: Automatic SQL generation from entity annotations
   - **Configuration**:
     ```properties
     spring.jpa.hibernate.ddl-auto=update  # Auto-update schema on startup
     spring.jpa.show-sql=true              # Log generated SQL
     ```

### 6. **RESTful API Design**
   - **Endpoints**: Standardized HTTP methods (GET, POST, PUT, DELETE)
   - **Resource-Oriented**: URLs represent resources, not actions
   - **Status Codes**: Proper HTTP status codes (200, 201, 400, 404, 500, etc.)

### 7. **Data Transfer Objects (DTOs)**
   - **Purpose**: Decouple API contracts from internal entity structures
   - **Benefit**: Allows database schema changes without affecting clients
   - **Example**: `QuizQuestionsDto` shields clients from Question entity details

### 8. **Global Exception Handling**
   - **Pattern**: Centralized exception handling across the application
   - **Implementation**: `@ControllerAdvice` with `@ExceptionHandler`
   - **Benefit**: Consistent error response format for all endpoints

### 9. **Configuration Management**
   - **Environment Variables**: Database credentials via `${DB_URL}`, `${DB_USER}`, `${DB_PASSWORD}`
   - **Externalized Config**: Keeps sensitive data out of version control
   - **Profile-Based**: Different configurations for dev, test, production

### 10. **Lombok Library**
   - **Purpose**: Reduce boilerplate code
   - **Features Used**:
     - `@Data`: Auto-generates getters, setters, equals, hashCode, toString
     - `@RequiredArgsConstructor`: Constructor for final fields
     - `@Entity`, `@Getter`, `@Setter`
   - **Benefit**: Clean, readable code

---

## 🚀 Installation & Setup

### Prerequisites
- **Java 21+**: Download from [Oracle JDK](https://www.oracle.com/java/technologies/downloads/)
- **Maven 3.8+**: Download from [Apache Maven](https://maven.apache.org/)
- **PostgreSQL 12+**: Download from [PostgreSQL](https://www.postgresql.org/download/)
- **Git**: For version control

### Step 1: Clone the Repository
```bash
git clone <repository-url>
cd "QuizApp - Microservices"
```

### Step 2: Configure PostgreSQL Database
```bash
# Login to PostgreSQL
psql -U postgres

# Create database
CREATE DATABASE quiz_app;
CREATE DATABASE question_db;

# Verify creation
\l
```

### Step 3: Set Environment Variables
Add the following environment variables to your system or `.env` file:

```bash
# Database Configuration
DB_URL=jdbc:postgresql://localhost:5432/quiz_app
DB_USER=postgres
DB_PASSWORD=your_password
```

**For Windows (Command Prompt)**:
```cmd
setx DB_URL "jdbc:postgresql://localhost:5432/quiz_app"
setx DB_USER "postgres"
setx DB_PASSWORD "your_password"
```

**For Windows (PowerShell)**:
```powershell
[Environment]::SetEnvironmentVariable("DB_URL", "jdbc:postgresql://localhost:5432/quiz_app", "User")
[Environment]::SetEnvironmentVariable("DB_USER", "postgres", "User")
[Environment]::SetEnvironmentVariable("DB_PASSWORD", "your_password", "User")
```

**For Linux/Mac**:
```bash
export DB_URL="jdbc:postgresql://localhost:5432/quiz_app"
export DB_USER="postgres"
export DB_PASSWORD="your_password"
```

### Step 4: Build All Services
```bash
# Build Api-Gateway
cd Api-Gateway
mvn clean install
cd ..

# Build Service-Registry
cd Service-Registry
mvn clean install
cd ..

# Build Question-Service
cd Question-Service
mvn clean install
cd ..

# Build Quiz-Service
cd Quiz-Service
mvn clean install
cd ..
```

---

## ▶️ Running the Services

**Important**: Start services in this order to ensure proper registration:

### 1. Start Service Registry (Eureka)
```bash
cd Service-Registry
mvn spring-boot:run
# Service available at: http://localhost:8761
```

### 2. Start Question Service
```bash
cd Question-Service
mvn spring-boot:run
# Service running on port 8070
```

### 3. Start Quiz Service
```bash
cd Quiz-Service
mvn spring-boot:run
# Service running on port 8090
```

### 4. Start API Gateway
```bash
cd Api-Gateway
mvn spring-boot:run
# Gateway available at: http://localhost:8080
```

### Verify Services are Running
Open browser and check:
- **Eureka Dashboard**: http://localhost:8761/
  - Should show `QUESTION-SERVICE` and `QUIZ-SERVICE` as registered instances

---

## 📡 API Endpoints

All endpoints can be called through the **API Gateway** (`http://localhost:8080`) or directly from individual services.

### Question Service Endpoints

**Base URL**: `http://localhost:8080/question` (via Gateway) or `http://localhost:8070/question` (direct)

| Method | Endpoint | Description | Request | Response |
|--------|----------|-------------|---------|----------|
| GET | `/allQuestions` | Get all questions | - | Array of Question objects |
| GET | `/category/{category}` | Get questions by category | - | Array of filtered Question objects |
| POST | `/addQuestion` | Add new question | Question object | Created Question with ID |
| PUT | `/updateQuestion/{id}` | Update question | Question object | Updated Question object |
| DELETE | `/deleteQuestion/{id}` | Delete question | - | 204 No Content |
| GET | `/generate?category=X&numQ=Y` | Get random questions for quiz | - | Array of question IDs |
| POST | `/getQuestions` | Get full question objects by IDs | Array of IDs | Array of QuizQuestionsDto |
| POST | `/getScore` | Calculate score from answers | Array of QuizSubmitRequestDto | Integer score |

#### Example Requests

**GET - Fetch all questions**
```bash
curl -X GET "http://localhost:8080/question/allQuestions"
```

**GET - Questions by category**
```bash
curl -X GET "http://localhost:8080/question/category/Java"
```

**POST - Add a question**
```bash
curl -X POST "http://localhost:8080/question/addQuestion" \
  -H "Content-Type: application/json" \
  -d '{
    "questionTitle": "What is Java?",
    "option1": "Programming Language",
    "option2": "Coffee",
    "option3": "Island",
    "option4": "Person",
    "rightAnswer": "1",
    "difficultLevel": "Easy",
    "category": "Java"
  }'
```

**GET - Generate questions for quiz**
```bash
curl -X GET "http://localhost:8080/question/generate?category=Java&numQ=5"
```

**POST - Get questions by IDs**
```bash
curl -X POST "http://localhost:8080/question/getQuestions" \
  -H "Content-Type: application/json" \
  -d '[1, 2, 3, 4, 5]'
```

**POST - Calculate score**
```bash
curl -X POST "http://localhost:8080/question/getScore" \
  -H "Content-Type: application/json" \
  -d '[
    {"id": 1, "response": "1"},
    {"id": 2, "response": "2"},
    {"id": 3, "response": "3"}
  ]'
```

---

### Quiz Service Endpoints

**Base URL**: `http://localhost:8080/quiz` (via Gateway) or `http://localhost:8090/quiz` (direct)

| Method | Endpoint | Description | Request | Response |
|--------|----------|-------------|---------|----------|
| POST | `/create` | Create a new quiz | Query params: category, numQ, title | Quiz ID |
| GET | `/getQuiz/{id}` | Get quiz with questions | - | Array of QuizQuestionsDto |
| POST | `/submitQuiz/{id}` | Submit quiz answers and get score | Array of QuizSubmitRequestDto | Score with message |

#### Example Requests

**POST - Create a quiz**
```bash
curl -X POST "http://localhost:8080/quiz/create?category=Java&numQ=5&title=Java%20Basics"
```

**GET - Get quiz questions**
```bash
curl -X GET "http://localhost:8080/quiz/getQuiz/1"
```

**POST - Submit quiz**
```bash
curl -X POST "http://localhost:8080/quiz/submitQuiz/1" \
  -H "Content-Type: application/json" \
  -d '[
    {"id": 1, "response": "1"},
    {"id": 2, "response": "2"},
    {"id": 3, "response": "3"}
  ]'
```

---

### Data Transfer Objects (DTOs)

#### QuizQuestionsDto
```json
{
  "id": 1,
  "questionTitle": "What is Java?",
  "option1": "Programming Language",
  "option2": "Coffee",
  "option3": "Island",
  "option4": "Person",
  "category": "Java"
}
```

#### QuizSubmitRequestDto
```json
{
  "id": 1,
  "response": "1"
}
```

#### ErrorResponseDto
```json
{
  "status": 404,
  "message": "Resource not found",
  "timestamp": "2025-08-26T17:03:18"
}
```

---

## 🗄️ Database Configuration

### PostgreSQL Setup

#### Database Creation
```sql
-- Create databases
CREATE DATABASE quiz_app;
CREATE DATABASE question_db;

-- Switch to quiz_app database
\c quiz_app

-- Tables are auto-created by Hibernate (spring.jpa.hibernate.ddl-auto=update)
```

#### Database Credentials
Configure via environment variables:
```properties
DB_URL=jdbc:postgresql://localhost:5432/quiz_app
DB_USER=postgres
DB_PASSWORD=your_password
```

#### Entity Relationships

**Question Table** (Question-Service)
```sql
CREATE TABLE question (
    id SERIAL PRIMARY KEY,
    question_title VARCHAR(255),
    option_1 VARCHAR(255),
    option_2 VARCHAR(255),
    option_3 VARCHAR(255),
    option_4 VARCHAR(255),
    right_answer VARCHAR(10),
    difficult_level VARCHAR(50),
    category VARCHAR(100)
);
```

**Quiz Table** (Quiz-Service)
```sql
CREATE TABLE quiz (
    id SERIAL PRIMARY KEY,
    title VARCHAR(255),
    category VARCHAR(100),
    questions_ids TEXT,  -- Comma-separated question IDs
    created_at TIMESTAMP
);
```

---

## 🔄 Service Communication Flow

### Quiz Submission Flow

```
1. Client submits quiz via API Gateway
   POST /quiz/submitQuiz/1
        │
        └─→ API Gateway routes to Quiz-Service (8090)
                │
                └─→ QuizController.submitQuiz()
                        │
                        └─→ QuizService.calculateQuizScore()
                                │
                                ├─→ Fetch quiz from DB
                                │
                                ├─→ Use OpenFeign to call Question-Service
                                │   (Quiz-Service discovers QUESTION-SERVICE via Eureka)
                                │        │
                                │        └─→ Question-Service calculates score
                                │                │
                                │                └─→ Returns score: 75
                                │
                                └─→ Return "Quiz Score: 75" to client
```

### Service Discovery Flow

```
1. Question-Service starts
   └─→ Registers with Eureka at http://localhost:8761/eureka/
       Service Name: QUESTION-SERVICE (Port: 8070)

2. Quiz-Service starts
   └─→ Registers with Eureka
       Service Name: QUIZ-SERVICE (Port: 8090)
   └─→ OpenFeign client queries Eureka for QUESTION-SERVICE location
       Eureka returns: localhost:8070

3. API Gateway starts
   └─→ Routes /quiz/** to lb://QUIZ-SERVICE (load-balanced)
       Eureka resolves to localhost:8090
   └─→ Routes /question/** to lb://QUESTION-SERVICE
       Eureka resolves to localhost:8070

4. Client calls API Gateway
   GET http://localhost:8080/quiz/getQuiz/1
   └─→ Gateway knows all service locations from Eureka
   └─→ Routes request to Quiz-Service
```

---

## 📊 Configuration Summary

| Service | Port | Database | Eureka Role | Key Features |
|---------|------|----------|------------|--------------|
| Service-Registry | 8761 | None | Eureka Server | Service registry, health monitoring |
| Api-Gateway | 8080 | None | Eureka Client | Request routing, load balancing |
| Question-Service | 8070 | PostgreSQL | Eureka Client | Question CRUD, scoring logic |
| Quiz-Service | 8090 | PostgreSQL | Eureka Client | Quiz management, inter-service calls |

---

## 🔐 Security Considerations

1. **Database Credentials**: Use environment variables, never hardcode
2. **Network Security**: Use Spring Security for API authentication (future enhancement)
3. **Data Validation**: Implement input validation on all endpoints
4. **HTTPS**: Enable SSL/TLS in production
5. **CORS**: Configure Cross-Origin Resource Sharing as needed

---

## 🧪 Testing

```bash
# Run unit tests for all services
cd Question-Service && mvn test && cd ..
cd Quiz-Service && mvn test && cd ..
cd Api-Gateway && mvn test && cd ..
cd Service-Registry && mvn test && cd ..
```

---

## 📈 Scalability & Performance

- **Horizontal Scaling**: Add multiple instances of Question-Service or Quiz-Service
- **Load Balancing**: API Gateway automatically load-balances via Eureka
- **Database Optimization**: Add indexes on `category` and `quiz_id` columns
- **Caching**: Implement Redis for frequently accessed questions
- **Connection Pooling**: Configure HikariCP for database connections

---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/new-feature`
3. Commit changes: `git commit -m "Add new feature"`
4. Push to branch: `git push origin feature/new-feature`
5. Submit a Pull Request

---

## 📝 License

This project is licensed under the MIT License. See LICENSE file for details.

---

## 📞 Support & Contact

For issues, questions, or suggestions, please create an issue in the repository or contact the development team.

---

## 🎓 Learning Resources

- [Spring Cloud Documentation](https://spring.io/projects/spring-cloud)
- [Netflix Eureka Guide](https://github.com/Netflix/eureka/wiki)
- [Spring Boot Data JPA](https://spring.io/projects/spring-data-jpa)
- [OpenFeign Documentation](https://github.com/OpenFeign/feign)
- [PostgreSQL Documentation](https://www.postgresql.org/docs/)

---

**Last Updated**: August 26, 2025  
**Version**: 1.0.0

---

# 👨‍💻 Author

**Bharath**

Cloud & DevOps Enthusiast | Backend Engineering | AWS | CI/CD

GitHub: https://github.com/Bharath77Bharath
