# Library Management REST Service

A RESTful backend service built with **Spring Boot**, **Spring Data JPA**, and **MySQL** that enables publishers to publish books, filter inventory, update pricing, and clean up out-of-stock records.

---

## Tech Stack

* **Java 17+**
* **Spring Boot 3.x** (Spring Web, Spring Data JPA, Bean Validation)
* **MySQL 8.x**
* **Lombok**
* **Maven**

---

## Project Structure

```text
src/main/
├── java/com/library/
│   ├── controller/            # REST API endpoints (PublisherController, BookController)
│   ├── dto/                   # Request & Response Data Transfer Objects
│   ├── entity/                # JPA Entities (Publisher, Book)
│   ├── enums/                 # Domain Enums (PublisherType, BookCategory, BookStatus)
│   ├── custom_exception/      # Custom exceptions & GlobalExceptionHandler
│   ├── repository/            # Spring Data JPA repositories
│   └── service/               # Business logic & transactional operations
└── resources/
    ├── application.properties
    └── data.sql               # Initial seed data for publishers and books
```

---

## Getting Started

### Prerequisites
* **JDK 17** or higher installed
* **Maven 3.8+** installed
* **MySQL Server** running locally on port `3306`

### 1. Clone the Repository
```bash
git clone <your-repository-url>
cd library-management-service
```

### 2. Configure Database Credentials
Open `src/main/resources/application.properties` and update your MySQL username and password:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/library_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=your_mysql_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.defer-datasource-initialization=true
spring.sql.init.mode=always
```

### 3. Run the Application
```bash
mvn spring-boot:run
```
*The database (`library_db`), tables (`publishers`, `books`), and sample records from `data.sql` will be created automatically on startup.*

---

## Preloaded Sample Data (`data.sql`)

When the application starts, the following sample records are seeded automatically:

**Publishers:**

| ID | Name | Email | Country | Type | Established Date |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `1` | Pearson Education | `contact@pearson.com` | UK | `EDUCATIONAL` | `1844-01-01` |
| `2` | O'Reilly Media | `info@oreilly.com` | USA | `COMMERCIAL` | `1978-06-01` |
| `3` | Springer Nature | `support@springernature.com` | Germany | `RESEARCH` | `2015-05-01` |
| `4` | McGraw Hill | `help@mheducation.com` | USA | `EDUCATIONAL` | `1888-01-01` |

**Books:**

| ID | Title | Author | Price | Category | Status | Publisher ID |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| `1` | Effective Java | Joshua Bloch | `45.50` | `TECHNOLOGY` | `AVAILABLE` | `2` (O'Reilly) |
| `2` | Clean Code | Robert C. Martin | `40.00` | `TECHNOLOGY` | `AVAILABLE` | `1` (Pearson) |
| `3` | Outdated Anatomy Guide | John Smith | `30.00` | `MEDICAL` | `OUT_OF_STOCK` | `3` (Springer) |

---

## API Reference & Postman Testing Guide

Base URL: `http://localhost:8080`

### 1. List All Publishers by Country
Retrieves all publishers located in a specific country (case-insensitive).

* **Method & Endpoint:** `GET /api/publishers?country=USA`
* **Expected Status:** `200 OK`
* **Sample Response:**
```json
[
  {
    "id": 2,
    "name": "O'Reilly Media",
    "email": "info@oreilly.com",
    "country": "USA",
    "publisherType": "COMMERCIAL",
    "establishedDate": "1978-06-01"
  },
  {
    "id": 4,
    "name": "McGraw Hill",
    "email": "help@mheducation.com",
    "country": "USA",
    "publisherType": "EDUCATIONAL",
    "establishedDate": "1888-01-01"
  }
]
```

---

### 2. Add a New Book
Creates a new book associated with an existing publisher. All fields are mandatory.

* **Method & Endpoint:** `POST /api/books`
* **Headers:** `Content-Type: application/json`
* **Request Body (Test 2a - Available Book):**
```json
{
  "title": "Spring in Action",
  "author": "Craig Walls",
  "price": 49.99,
  "category": "TECHNOLOGY",
  "publishedDate": "2022-03-01",
  "status": "AVAILABLE",
  "publisherId": 2
}
```
* **Request Body (Test 2b - Out-of-Stock Book for Delete Test):**
```json
{
  "title": "Legacy Java Servlets",
  "author": "Jane Doe",
  "price": 19.99,
  "category": "TECHNOLOGY",
  "publishedDate": "2005-07-15",
  "status": "OUT_OF_STOCK",
  "publisherId": 2
}
```
* **Expected Status:** `201 Created`

---

### 3. List All Available Books by Category
Returns only books with status `AVAILABLE` matching the specified category (`SCIENCE`, `TECHNOLOGY`, `MEDICAL`, `FICTION`).

* **Method & Endpoint:** `GET /api/books/available?category=TECHNOLOGY`
* **Expected Status:** `200 OK`
* **Expected Result:** Returns *Effective Java*, *Clean Code*, and *Spring in Action* (excludes *Legacy Java Servlets* because its status is `OUT_OF_STOCK`).

---

### 4. Update Book Price by Publisher and Title
Updates the price of a specific book belonging to a given publisher.

* **Method & Endpoint:** `PATCH /api/publishers/2/books/price?title=Effective Java`
* **Headers:** `Content-Type: application/json`
* **Request Body:**
```json
{
  "price": 55.00
}
```
* **Expected Status:** `200 OK`
* **Expected Result:** Returns the updated *Effective Java* record with `"price": 55.0`.

---

### 5. Delete All Out-of-Stock Books of a Specific Publisher
Deletes all books marked `OUT_OF_STOCK` for the specified publisher ID.

* **Method & Endpoint:** `DELETE /api/publishers/2/books/out-of-stock`
* **Expected Status:** `200 OK`
* **Sample Response:**
```json
{
  "message": "Successfully deleted 1 out-of-stock book(s) for publisher ID 2"
}
```

---

### 6. Error Handling Verification
Test global exception handling using invalid inputs or non-existent IDs:

| Test Scenario | Request | Expected Status | Error Type |
| :--- | :--- | :--- | :--- |
| **Country not found** | `GET /api/publishers?country=Mars` | `404 Not Found` | `ResourceNotFoundException` |
| **Invalid publisher ID** | `POST /api/books` with `"publisherId": 999` | `404 Not Found` | `ResourceNotFoundException` |
| **Negative price / blank title** | `POST /api/books` with `"price": -10` | `400 Bad Request` | `MethodArgumentNotValidException` |
| **Invalid Enum value** | `GET /api/books/available?category=HISTORY` | `400 Bad Request` | `MethodArgumentTypeMismatchException` |
