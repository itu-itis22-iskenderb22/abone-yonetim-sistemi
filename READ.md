Subscriber Management System
Enterprise-Grade Backend API – Spring Boot 3
Project Overview

Subscriber Management System is a production-oriented RESTful API built with Java 17 and Spring Boot 3, designed to demonstrate enterprise backend development standards.

The project showcases secure authentication, role-based authorization, scalable data access, clean architecture principles, centralized error handling, and test-driven service layer validation.

It is developed as a portfolio-grade backend system reflecting real-world architectural practices.

Objective

To implement and demonstrate:

Stateless JWT-based authentication

Role-Based Access Control (RBAC)

Layered & maintainable architecture

Pagination, sorting, and dynamic filtering

Centralized exception handling

Unit testing with mocking

Interactive API documentation

Clean, readable, and scalable codebase

Tech Stack
Category	         Technology
Language	         Java 17
Framework	         Spring Boot 3
Security	         Spring Security + JWT (Stateless)
Data Access	         Spring Data JPA
Database	         H2 (In-Memory)
Documentation	     Swagger / OpenAPI 3
Testing	             JUnit 5, Mockito
Build Tool	         Maven
Code Optimization	 Lombok


Security Architecture
Stateless JWT Authentication

No server-side session management

Token-based request validation

Secure authentication flow

Role-Based Access Control (RBAC)
Role	Permissions
USER	View and filter subscribers
ADMIN	Create and delete subscribers

Testing Strategy

Service layer tested independently

Repository layer mocked with Mockito

Business logic verification via JUnit 5

Focus on deterministic and isolated unit tests


Architecture

The project follows a clean layered architecture:

controller/
service/
repository/
security/
exception/
dto/
config/

Principles applied:

Separation of Concerns

Dependency Injection

SOLID principles

Clean code conventions

Stateless API design

API Documentation

Interactive API documentation is available via Swagger UI:

http://localhost:8080/swagger-ui/index.html

Developers can:

Test endpoints directly

Authorize via JWT

Inspect request/response schemas

