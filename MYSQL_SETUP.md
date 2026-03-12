# MySQL Migration & Deployment Guide

## What Changed (MongoDB → MySQL)

| File | Change |
|------|--------|
| `pom.xml` | Removed `spring-boot-starter-data-mongodb`, added `spring-boot-starter-data-jpa` + `mysql-connector-java` |
| `model/JobPostModel.java` | Replaced `@Document` with `@Entity @Table`; techs stored as comma-separated TEXT column |
| `interfaces/JobPostRepository.java` | Now extends `JpaRepository` instead of `MongoRepository` |
| `interfaces/SearchRepoImplements.java` | Replaced MongoDB client query with JPA `EntityManager` JPQL LIKE search |
| `resources/application.properties` | New file — MySQL datasource, Hibernate dialect, JPA config |
| `resources/data.sql` | New file — SQL seed data equivalent to `db.txt` |

---

## Step 1 — Create the MySQL Database

```sql
CREATE DATABASE job_portal_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

---

## Step 2 — Configure Your Credentials

Edit `backend/src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/job_portal_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=YOUR_ACTUAL_PASSWORD   ← change this
```

---

## Step 3 — Run the Backend

```bash
cd backend
./mvnw spring-boot:run
```

Spring Boot will:
- Auto-create the `job_posts` table (via `ddl-auto=update`)
- Auto-insert the 10 seed rows from `data.sql`
- Start on http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui.html

---

## Step 4 — Run the Frontend

```bash
cd frontend
npm install
npm run dev
```

Frontend runs on http://localhost:5173

---

## API Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| GET | `/job-posts` | Get all job posts |
| GET | `/job-posts/{text}` | Search jobs by keyword (profile / desc / techs) |
| POST | `/create-job-post` | Create a new job post |

---

## MySQL Table Structure

```sql
CREATE TABLE job_posts (
  id        BIGINT AUTO_INCREMENT PRIMARY KEY,
  profile   VARCHAR(255) NOT NULL,
  `desc`    TEXT,
  exp       INT NOT NULL,
  techs     TEXT   -- comma-separated: "java,spring,microservices"
);
```
