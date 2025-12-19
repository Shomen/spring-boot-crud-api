# CRUD API - Spring Boot Product Management

A RESTful CRUD API built with Spring Boot 4.0.0 and Java 25 for managing products. This project demonstrates best practices including TDD, DTOs, validation, exception handling, and comprehensive testing.

## Features

- ✅ Full CRUD operations (Create, Read, Update, Delete)
- ✅ Input validation with Bean Validation
- ✅ Custom exception handling
- ✅ DTO pattern for API layer separation
- ✅ Comprehensive unit and integration tests
- ✅ MySQL database integration
- ✅ RESTful API design

## Prerequisites

- Java 25
- Maven 3.6+
- MySQL 8.0+ (or compatible)

## Setup

1. **Configure Database**
   
   Update `src/main/resources/application.properties` with your MySQL credentials:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/crudapi_db?createDatabaseIfNotExist=true
   spring.datasource.username=root
   spring.datasource.password=your_password_here
   ```

2. **Run the application**
   ```bash
   .\mvnw.cmd spring-boot:run
   ```
   
   Application starts on `http://localhost:8080`

## API Endpoints

Base URL: `http://localhost:8080/api/products`

- `POST /api/products` - Create product
- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID
- `PUT /api/products/{id}` - Update product
- `DELETE /api/products/{id}` - Delete product

## Testing

Run all tests:
```bash
.\mvnw.cmd test
```

## Technologies Used

- **Spring Boot** 4.0.0
- **Java** 25
- **Spring Data JPA**
- **MySQL**
- **JUnit 5**
- **Mockito**
- **AssertJ**

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.


---

**Note**: This is a learning project demonstrating Spring Boot best practices. Feel free to use, modify, and distribute as needed.
