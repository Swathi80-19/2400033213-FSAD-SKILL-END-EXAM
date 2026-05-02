# Movie Management System - HQL with Session Persistence

A Spring Boot application that demonstrates **Hibernate Query Language (HQL)** with session persistence to perform add and update operations on a `Movie` entity.

---

## 📌 Project Info

| Field        | Value                        |
|--------------|------------------------------|
| Package      | `com.klef.fsad.exam`         |
| Database     | `fsadendexam` (MySQL)        |
| DB Username  | `root`                       |
| Port         | `8080`                       |
| Java Version | 17                           |
| Framework    | Spring Boot                  |

---

## 🗂️ Project Structure

```
src/main/java/com/klef/fsad/exam/fsadendsem/
├── FsadendsemApplication.java       # Spring Boot entry point
├── model/
│   └── Movie.java                   # Entity class (id, name, status)
├── service/
│   └── MovieService.java            # HQL logic (persist + update)
└── controller/
    └── MovieController.java         # REST API endpoints
```

---

## 🎬 Movie Entity

The `Movie` class has the following fields:

| Field    | Column Name    | Type    |
|----------|----------------|---------|
| `id`     | `movie_id`     | int     |
| `name`   | `movie_name`   | String  |
| `status` | `movie_status` | String  |

---

## ⚙️ How It Works

### 1. Add Movie — Session Persistence
Uses `EntityManager.persist()` to save a new `Movie` object to the database.

```java
entityManager.persist(movie);
```

### 2. Update Movie — HQL with Positional Parameters
Uses HQL with positional parameters (`?1`, `?2`, `?3`) to update `name` and `status`.

```java
String hql = "UPDATE Movie m SET m.name = ?1, m.status = ?2 WHERE m.id = ?3";
entityManager.createQuery(hql)
    .setParameter(1, name)
    .setParameter(2, status)
    .setParameter(3, id)
    .executeUpdate();
```

---

## 🚀 API Endpoints

### ➕ Add Movie
- **Method:** `POST`
- **URL:** `http://localhost:8080/addmovie`
- **Body (JSON):**
```json
{
  "id": 1,
  "name": "Inception",
  "status": "Released"
}
```

### ✏️ Update Movie
- **Method:** `PUT`
- **URL:** `http://localhost:8080/updatemovie/{id}/{name}/{status}`
- **Example:** `http://localhost:8080/updatemovie/1/Interstellar/Running`

---

## 🛠️ Setup & Run

1. Create the MySQL database:
```sql
CREATE DATABASE fsadendexam;
```

2. Run the application:
```bash
mvn spring-boot:run
```

3. Server starts at: `http://localhost:8080`

---

## 👤 Author

- **GitHub:** Swathi80-19
- **Email:** 2400033213@kluniversity.in
