# Microservices Project

A distributed microservices architecture built with Spring Boot and Spring Cloud, featuring service registration, API gateway routing, and inter-service communication.

## Project Overview

This project implements a microservices-based system for managing users, projects, and issues. It leverages Spring Boot and Spring Cloud for building scalable, distributed applications.

### Services

1. **API Gateway** - Central entry point for all client requests
   - Spring Cloud Gateway Server WebMVC
   - Routes requests to appropriate microservices
   - Eureka client-enabled for service discovery

2. **Eureka Service** - Service Registry & Discovery Server
   - Spring Cloud Eureka Server
   - Manages service registration and health checks
   - Enables dynamic service discovery

3. **Issue Service** - Issue Management Microservice
   - Spring Boot WebMVC with Spring Data JPA
   - MySQL database integration
   - OpenAPI/Swagger used for testing
   - REST APIs for CRUD operations on issues

4. **User Service** - User Management Microservice
   - Spring Boot WebMVC
   - Feign client for inter-service communication
   - OpenAPI/Swagger used for testing
   - REST APIs for user management

5. **Project Service** - Project Management Microservice
   - Spring Boot WebMVC
   - Feign client for inter-service communication
   - OpenAPI/Swagger used for testing
   - REST APIs for project management

## Technology Stack

- **Framework**: Spring Boot 4.1.0
- **Cloud**: Spring Cloud 2025.1.2
- **Language**: Java 17
- **Build Tool**: Maven
- **Database**: MySQL
- **API Documentation**: SpringDoc OpenAPI (Swagger)
- **Service Discovery**: Spring Eureka

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+
- Git

## Project Structure

```
├── api-gateway/              # API Gateway service
│   ├── src/
│   ├── pom.xml
│   └── ...
├── eureka-service/           # Eureka server
│   ├── src/
│   ├── pom.xml
│   └── ...
├── issue-service/            # Issue microservice
│   ├── src/
│   ├── pom.xml
│   └── ...
├── user-service/             # User microservice
│   ├── src/
│   ├── pom.xml
│   └── ...
├── project-service/          # Project microservice
│   ├── src/
│   ├── pom.xml
│   └── ...
└── README.md                 # This file
```

## Getting Started

### 1. Clone the Repository

```bash
git clone <repository-url>
cd <project-directory>
```

### 2. Configure MySQL Database

Create a MySQL database and update connection properties in each service's `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/<database-name>
spring.datasource.username=<your-username>
spring.datasource.password=<your-password>
```

### 3. Build All Services

Build individual services:

```bash
cd <service-name>
mvn clean install
```

### 4. Start Services in Order

Start the services in the following order:

#### 1. Eureka Service (Service Registry)
```bash
cd eureka-service
mvn spring-boot:run
```
Eureka Dashboard: `http://localhost:8761`

#### 2. API Gateway
```bash
cd api-gateway
mvn spring-boot:run
```
Gateway URL: `http://localhost:8085`

#### 3. User Service
```bash
cd user-service
mvn spring-boot:run
```

#### 4. Project Service
```bash
cd project-service
mvn spring-boot:run
```

#### 5. Issue Service
```bash
cd issue-service
mvn spring-boot:run
```

Issue Service Swagger UI: `http://localhost:8082/swagger-ui.html`

## Default Ports

| Service | Port |
|---------|------|
| Eureka Server | 8761 |
| API Gateway | 8085 |
| User Service | 8080 |
| Project Service | 8081 |
| Issue Service | 8082 |

## API Endpoints

### Via API Gateway (http://localhost:8085)

- **User Service**: `/api/users/**`
- **Project Service**: `/api/projects/**`
- **Issue Service**: `/api/issues/**`

### Direct Service Access

- **User Service**: `http://localhost:8080/api/users/**`
- **Project Service**: `http://localhost:8081/api/projects/**`
- **Issue Service**: `http://localhost:8082/api/issues/**`

## Service Discovery

All microservices register with Eureka upon startup. The API Gateway and services use Eureka for dynamic service discovery, eliminating the need for hardcoded URLs.

## Inter-Service Communication

- Services use **Feign Client** for declarative REST communication
- Service names are resolved through Eureka Server


## Database Setup

Each service manages its own database schema.

---

**Last Updated**: August 2026
