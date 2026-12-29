# Placement Experience Hub
A web platform where students share and search real interview
experiences by company, role and difficulty.

## Tech stack

Spring Boot, JPA, MySQL, React (planned)

## Status

In progress. Backend API for posts is working.

## API endpoints

| Method | URL | Description |
|--------|-----|-------------|
| POST | /api/posts | Create a post (title and content required) |
| GET | /api/posts | Get all posts |
| GET | /api/posts?company=Amazon | Get posts for one company |
| GET | /api/posts/{id} | Get one post (404 if not found) |
| POST | /api/auth/register | Register a user (409 if email exists) |
| POST | /api/auth/login | Log in (401 for wrong email or password) |

## How to run

1. Create a MySQL database named `placementhub`.
2. Set the environment variable `DB_PASSWORD` to your MySQL root password.
3. From the `backend` folder, run `./mvnw spring-boot:run`.
4. The API runs on `http://localhost:8081`.
