# Testing Automation Platform

This is a backend platform for testing APIs individually and chaining them into complex workflows. It is built with Java 21, Spring Boot 3, and uses Karate for test execution.

## Core Features

-   **RESTful API**: A clean OpenAPI interface for managing all testing assets.
-   **Dynamic Test Execution**: Uses Karate to dynamically generate and run tests based on stored configurations.
-   **Workflow Chaining**: Link individual test cases into sequential chains, passing data between steps.
-   **Database Persistence**: Stores all services, endpoints, test cases, chains, and run results in a PostgreSQL database.
-   **JWT Authentication**: Secured with Spring Security and JWT, with three roles: `ADMIN`, `MAINTAINER`, and `VIEWER`.
-   **Containerized**: Packaged with Docker and Docker Compose for easy setup and deployment.

## Tech Stack

-   **Backend**: Java 21, Spring Boot 3.2
-   **Build**: Maven
-   **Database**: PostgreSQL
-   **Testing Engine**: Karate
-   **API Documentation**: springdoc-openapi
-   **Security**: Spring Security, JWT

## Prerequisites

-   Docker
-   Docker Compose

## Quickstart

1.  **Clone the repository:**
    ```sh
    git clone <repository-url>
    cd testing-automation-platform
    ```

2.  **Set up environment variables:**
    Copy the example `.env` file. This file contains the secret key for JWT generation.
    ```sh
    cp .env.example .env
    ```
    *For production environments, you should generate a new, secure key and replace the value in the `.env` file. You can generate a new key using OpenSSL:*
    ```sh
    openssl rand -base64 32
    ```

3.  **Run the application:**
    Use Docker Compose to build and run the application and the PostgreSQL database.
    ```sh
    docker compose up --build
    ```
    The application will be available at `http://localhost:8080`.

## API Documentation

Once the application is running, you can access the API documentation:

-   **Swagger UI**: `http://localhost:8080/docs`
-   **ReDoc**: `http://localhost:8080/redoc`
-   **OpenAPI Spec**: `http://localhost:8080/api-docs`

## Example Usage

The application is seeded with sample data, including three users (`admin`, `maintainer`, `viewer`) with the password `password`.

1.  **Get a JWT Token:**
    Use the `/api/auth/login` endpoint to get a token for the `admin` user.
    ```sh
    curl -X POST http://localhost:8080/api/auth/login \
    -H "Content-Type: application/json" \
    -d '{"username": "admin", "password": "password"}'
    ```
    This will return an `accessToken`.

2.  **Make an Authenticated Request:**
    Use the token to make an authenticated request, for example, to get all services.
    ```sh
    TOKEN="your-jwt-token-here"

    curl -X GET http://localhost:8080/api/services \
    -H "Authorization: Bearer $TOKEN"
    ```

3.  **Trigger a Test Run:**
    The seed data includes a test case to get a post from JSONPlaceholder. You can trigger it using the `/api/runs` endpoint.
    ```sh
    curl -X POST http://localhost:8080/api/runs \
    -H "Authorization: Bearer $TOKEN" \
    -H "Content-Type: application/json" \
    -d '{"testCaseId": "a1b2c3d4-e5f6-7890-1234-567890abcdef"}'
    ```
    This will return a `202 Accepted` response with the initial state of the run. You can then use the `id` from the response to check the status and results.

## Running Tests

To run the application's unit and integration tests, you can use the Maven wrapper:
```sh
./mvnw test
```
