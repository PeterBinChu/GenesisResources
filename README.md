# Genesis Resources

## Project overview

Genesis Resources is a final Spring Boot project that implements a simple registration system for survivors in a post-apocalyptic world. The goal of the application is to help the company Genesis Resources register users and distribute important resources fairly.

The application provides a REST API for managing users. It supports creating a new user, getting information about one user, getting information about all users, updating user information, and deleting a user.

Each user has:

- `id` — database identifier
- `name` — user name
- `surname` — user surname
- `personID` — unique 12-character identifier provided from `dataPersonId.txt`
- `uuid` — automatically generated unique UUID

The application validates that:

- `name` is required
- `personID` must have exactly 12 characters
- `personID` must exist in the `dataPersonId.txt` file
- `personID` must be unique in the database
- `uuid` is generated automatically for every new user

The project is divided into standard Spring layers:

- `controller` — REST endpoints
- `service` — business logic and validation
- `repository` — database access
- `entity` — database model
- `dto` — request and response objects
- `exception` — error handling

## Technologies used

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Gradle
- Postman

## REST API endpoints

### Create user

```http
POST /api/v1/users
```

Example request body:

```json
{
  "name": "Jack",
  "surname": "Walker",
  "personID": "jXa4g3H7oPq2"
}
```

### Get all users

```http
GET /api/v1/users
```

Returns basic information about all users.

### Get all users with details

```http
GET /api/v1/users?detail=true
```

Returns all users including `personID` and `uuid`.

### Get one user

```http
GET /api/v1/users/{id}
```

Returns basic information about one user.

### Get one user with details

```http
GET /api/v1/users/{id}?detail=true
```

Returns one user including `personID` and `uuid`.

### Update user

```http
PUT /api/v1/users
```

Example request body:

```json
{
  "id": 1,
  "name": "Jack",
  "surname": "Genesis"
}
```

Only `name` and `surname` can be updated.

### Delete user

```http
DELETE /api/v1/users/{id}
```

Deletes a user by ID.

## Database

The project uses an H2 database.

The database configuration is located in:

```text
src/main/resources/application.properties
```

The SQL file used for the database structure is:

```text
database.sql
```

This file contains the SQL command for creating the `users` table used by the application.

Example database structure:

```sql
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    surname VARCHAR(255),
    personid VARCHAR(12) NOT NULL UNIQUE,
    uuid VARCHAR(255) NOT NULL UNIQUE
);
```

## H2 Console

When the application is running, the H2 console can be opened in a browser:

```text
http://localhost:8080/h2-console
```

Use these values:

```text
JDBC URL: jdbc:h2:mem:genesisdb
User Name: sa
Password: leave empty
```

After connecting, users can be checked with:

```sql
SELECT * FROM USERS;
```

## Postman collection

The Postman collection used for testing the API is exported in this file:

```text
genesis-resources-postman.json
```

It contains requests for all required API operations:

- create user
- get all users
- get all users with details
- get one user
- get one user with details
- update user
- delete user

This file should be imported into Postman to test the REST API.

## How to run the project

1. Open the project in IntelliJ IDEA or another IDE.
2. Make sure Gradle dependencies are loaded.
3. Run the Spring Boot application.
4. Test the API using Postman with `genesis-resources-postman.json`.
5. Optionally check saved data in the H2 console.

## Submission files

The final submission should include:

```text
src/
build.gradle
database.sql
genesis-resources-postman.json
README.md
```

## Notes

The file `dataPersonId.txt` is used to simulate an external certification authority. Only `personID` values from this file are accepted when creating a new user.
