# Movie Management System

A simple Spring Boot REST API demonstrating Hibernate Query Language (HQL) and session persistence.

## Technologies Used
- Java 17
- Spring Boot
- Hibernate (HQL)
- MySQL

## Setup
1. Create a MySQL database named `fsadendexam`.
2. The application uses `root` as both the username and password. (Change according to your DB)
3. Run the application using `mvn spring-boot:run`. It will start on port `8080`.

## API Endpoints

### Add a Movie (Session Persistence)
- **Method:** `POST`
- **URL:** `http://localhost:8080/addmovie`
- **Body:**
```json
{
  "id": 1,
  "name": "Inception",
  "status": "Released"
}
```

### Update a Movie (HQL Positional Parameters)
- **Method:** `PUT`
- **URL:** `http://localhost:8080/updatemovie/{id}/{name}/{status}`
- **Example:** `http://localhost:8080/updatemovie/1/Interstellar/Running`

---
Author: Swathi80-19
