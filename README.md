# Shopping Mall Management System

A Java 17 Spring Boot REST API for managing shopping mall-related information using Spring Web, Spring Data JPA, and PostgreSQL.

## Overview

The Shopping Mall Management System is a backend application developed using Java and Spring Boot.

The project provides RESTful API endpoints for managing mall-related data and demonstrates the use of Spring Web, Spring Data JPA, and PostgreSQL for backend development and data persistence.

The APIs were tested using Postman, and PostgreSQL data was managed using pgAdmin.

## Features

* RESTful API development using Spring Boot
* CRUD operations for mall management data
* Database integration using PostgreSQL
* Data persistence using Spring Data JPA
* API testing using Postman
* Database management using pgAdmin
* Java 17 based backend application

## Technologies Used

* **Java 17**
* **Spring Boot**
* **Spring Web**
* **Spring Data JPA**
* **PostgreSQL**
* **Postman**
* **pgAdmin**

## Architecture

The application follows a layered backend structure:

```text
Client / Postman
       ↓
REST Controller
       ↓
Service Layer
       ↓
JPA Repository
       ↓
PostgreSQL Database
```

## API Operations

The application supports CRUD operations:

| Operation | HTTP Method | Purpose                 |
| --------- | ----------- | ----------------------- |
| Create    | POST        | Add new records         |
| Read      | GET         | Retrieve records        |
| Update    | PUT         | Update existing records |
| Delete    | DELETE      | Remove records          |

## Database

The project uses **PostgreSQL** as the relational database.

**Spring Data JPA** is used to interact with the database and manage persistent application data.

## API Testing

The REST endpoints were tested using **Postman** to verify API requests and responses.

## Database Management

**pgAdmin** was used to manage and inspect the PostgreSQL database.

## Getting Started

### Prerequisites

Install the following:

* Java 17
* Spring Boot
* PostgreSQL
* Postman
* pgAdmin

### Clone the Repository

```bash
git clone https://github.com/Sravya-0357/C2TC_SpringBoot.Sprint1.git
cd C2TC_SpringBoot.Sprint1
```

### Configure PostgreSQL

Create a PostgreSQL database and configure the database connection in the application's configuration file.

Update the database URL, username, and password according to your local PostgreSQL setup.

### Run the Application

Run the Spring Boot application from your IDE or using Maven.

Once the application is running, use Postman to test the REST API endpoints.

## Project Structure

The main project is located inside:

```text
ShoppingMallManagement_Mall/
```

The project follows a Spring Boot application structure with components for handling REST requests, business logic, data access, and database persistence.

## Key Learning Outcomes

Through this project, I gained practical experience in:

* Java 17
* Spring Boot
* REST API development
* Spring Web
* Spring Data JPA
* PostgreSQL
* CRUD operations
* API testing with Postman
* Database management with pgAdmin
* Backend application development

## Author

**Sravya Madireddy**

Computer Science and Engineering Graduate

GitHub: https://github.com/Sravya-0357

LinkedIn: https://www.linkedin.com/in/sravya-madireddy/
