# Ecommerce API - Spring Boot

## Project Overview

This project is a RESTful API built using Spring Boot that simulates an e-commerce product catalog. It demonstrates core HTTP fundamentals, REST principles, and CRUD operations using in-memory data storage.

The system allows users to create, retrieve, update, delete, and filter products through API endpoints.

---

## Technologies Used

* Java 17+ (or Java 25 if required)
* Spring Boot
* Spring Web
* Gradle (wrapper included)
* REST API principles

---

## How to Run the Application

### 1. Clone the Repository

```bash
git clone https://github.com/your-username/EcommerceApi.git
cd EcommerceApi
```

### 2. Run the Application

```bash
./gradlew bootRun
```

### 3. Access the API

```
http://localhost:8080/api/v1/products
```

---

## API Endpoints

### Get All Products

* Method: GET
* Endpoint: `/api/v1/products`
* Response: 200 OK

---

### Get Product by ID

* Method: GET
* Endpoint: `/api/v1/products/{id}`
* Response: 200 OK / 404 Not Found

---

### Filter Products

* Method: GET
* Endpoint:

```
/api/v1/products/filter?filterType={type}&filterValue={value}
```

#### Example:

```
/api/v1/products/filter?filterType=category&filterValue=Electronics
```

---

### Create Product

* Method: POST
* Endpoint: `/api/v1/products`
* Response: 201 Created

#### Sample Request Body:

```json
{
  "name": "Laptop",
  "description": "Gaming Laptop",
  "price": 50000,
  "category": "Electronics",
  "stockQuantity": 5
}
```

---

### Update Product (Full)

* Method: PUT
* Endpoint: `/api/v1/products/{id}`
* Response: 200 OK

---

### Update Product (Partial)

* Method: PATCH
* Endpoint: `/api/v1/products/{id}`
* Response: 200 OK

---

### Delete Product

* Method: DELETE
* Endpoint: `/api/v1/products/{id}`
* Response: 204 No Content

---

## HTTP Status Codes Used

| Status Code               | Description                |
| ------------------------- | -------------------------- |
| 200 OK                    | Successful GET, PUT, PATCH |
| 201 Created               | Successful POST            |
| 204 No Content            | Successful DELETE          |
| 400 Bad Request           | Invalid input              |
| 404 Not Found             | Product not found          |
| 500 Internal Server Error | Server error               |

---

## Testing the API

You can test the API using:

* Postman
* Thunder Client (VS Code)
* curl

### Example curl command:

```bash
curl http://localhost:8080/api/v1/products
```

---

## Validation Rules

* Product name is required and must be at least 2 characters
* Price must be a positive number
* Category is required
* Stock quantity must be non-negative

---

## Data Storage

* Uses in-memory storage (`List<Product>`)
* No database is required
* Data resets when the application restarts

---

## Known Limitations

* No persistent database (data is lost on restart)
* No authentication/authorization
* Basic validation only
* Not suitable for production use

---

## Pair Programming

This project was completed using pair programming:

* Driver: Responsible for coding
* Navigator: Responsible for reviewing and suggesting improvements

---

## Author

* Your Name Here

---

## References

* https://spring.io/projects/spring-boot
* https://restfulapi.net/
* https://developer.mozilla.org/en-US/docs/Web/HTTP/Status

---
