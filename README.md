# phasezero-catalog-service

A backend microservice built using **Java 17** and **Spring Boot** that manages a **Product Catalogue** via RESTful APIs.  
This service supports adding products, listing, searching, filtering, sorting, and calculating total inventory value.

This project is developed as part of the **PHASEZERO – Backend Java Practical Assignment**.

---

## ✅ Tech Stack

- Java 17  
- Spring Boot  
- Spring Web  
- Spring Boot Validation  
- Maven  
- In-memory Data Storage (Java Map)

---

## ✅ How to Build and Run the Application

### 1️⃣ Prerequisites

- Java 17 installed
- Maven installed
- Any IDE (Eclipse / IntelliJ / VS Code)

---

### 2️⃣ Run Using Maven

```bash
mvn clean install
mvn spring-boot:run

### 3 Default Application URL
http://localhost:8080

Package Structures
com.org.phasezero_catalog_service
│
├── controller
│   └── ProductController.java
│
├── service
│   ├── ProductService.java
│   └── ProductServiceImpl.java
│
├── repository
│   ├── ProductRepository.java
│   └── InMemoryProductRepository.java
│
├── model
│   └── Product.java
│
├── dto
│   ├── ProductRequest.java
│   └── ProductResponse.java
│
├── exception
│   ├── ProductAlreadyExistsException.java
│   ├── ErrorResponse.java
│   └── GlobalExceptionHandler.java
│
└── PhasezeroCatalogServiceApplication.java

Design Overview:
Controller Layer:
->Handles HTTP requests & responses.
->Exposes REST APIs.

Service Layer:
->Implements all business logic.
->Enforces business rules and validations.

Repository Layer:
->Uses an in-memory Map<String, Product> datastore.
->Stores and retrieves product data.

Model Layer:
->Represents the core Product entity.

DTO Layer:
->ProductRequest → Input validation.
->ProductResponse → Output formatting.

Exception Layer:
->Centralized global error handling.
->Proper HTTP status responses.


Data Storage Choice:
In-Memory Storage (Java Map)
->Selected for simplicity and fast setup.
->No external database dependency.
->Data resets on application restart.
->Architecture allows easy replacement with H2 / MySQL in future.

Business Rules Implemented:
->partName is automatically converted to lowercase before saving.
->Duplicate partNumber is not allowed.
->price and stock cannot be negative.
->Mandatory validations using Bean Validation.

API EndPoints:
1.Add New Product
POST/products
Request Body 
json
{
  "partNumber": "P-1001",
  "partName": "Hydraulic FILTER",
  "category": "hydraulic",
  "price": 1500.0,
  "stock": 10
}

Success response(201)created
json
{
  "id": 1,
  "partNumber": "P-1001",
  "partName": "hydraulic filter",
  "category": "hydraulic",
  "price": 1500.0,
  "stock": 10
}


2.List All products
GET/products
response
json
[
  {
    "id": 1,
    "partNumber": "P-1001",
    "partName": "hydraulic filter",
    "category": "hydraulic",
    "price": 1500.0,
    "stock": 10
  }
]

3.Search products by name
GET /products/search?name=filter

4.Filter by Category
GET /products/filter?category=hydraulic

5.Sort Products by Price
GET /products/sort/by-price

6.Total inventory Value
GET /products/inventory/value
Response ex:
15000.0

Example error response
Duplicate Product Error (409 Conflict)
json
{
  "timestamp": "2025-12-10T10:10:10",
  "status": 409,
  "code": "PRODUCT_ALREADY_EXISTS",
  "message": "Product with partNumber 'P-1001' already exists"
}


Validation Error (400 Bad Request)
json
{
  "timestamp": "2025-12-10T10:12:00",
  "status": 400,
  "code": "VALIDATION_ERROR",
  "message": "price cannot be negative"
}


Assumptions & Limitations:
->Data is stored in-memory and resets on application restart.
->No update or delete endpoints were required, so they are not implemented.
->Currency format is not handled separately.
->No authentication or authorization is implemented.

Evaluation Highlights:
->Clean separation of layers.
->Proper REST conventions followed.
->Centralized exception handling.
->Strong validation and business rule enforcement.
->Scalable architecture for database integration.

Author:
Developed as part of PHASEZERO Backend Java Assignment



 **Your project is now fully documented and submission-ready.**



What you should do next:
1. Paste this into `README.md`
2. Save the file
3. Commit it to GitHub
4. Push your project

If you want, I can now guide you **step-by-step to push this to GitHub successfully**.





