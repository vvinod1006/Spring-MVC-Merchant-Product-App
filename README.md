# Merchant Product Management System

A web-based Merchant Product Management System developed using **Java, Spring MVC, Hibernate, JSP, and MySQL**. The application allows merchants to register, securely log in, manage their accounts, and maintain their product inventory through a user-friendly dashboard.

## Overview

The project follows the **Spring MVC architecture** with a layered approach, separating presentation, controller, business logic, and database operations.

It demonstrates the implementation of MVC architecture, dependency injection, Hibernate ORM, session management, and database connectivity in a Java web application.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring MVC | Web application framework |
| Hibernate | ORM and database operations |
| JSP | Frontend and presentation layer |
| HTML5 & CSS3 | Web page structure and styling |
| Bootstrap | Responsive UI design |
| MySQL | Database |
| Maven | Dependency management and build |
| Apache Tomcat 9 | Application server |
| Eclipse IDE | Development environment |

## Application Architecture

The application follows a layered architecture:

```text
JSP (Frontend)
      |
      v
DispatcherServlet
      |
      v
Controller Layer
      |
      v
Service Layer
      |
      v
Repository / DAO Layer
      |
      v
Hibernate ORM
      |
      v
MySQL Database
```

## Features

### Merchant Management
- Merchant registration.
- Merchant login and authentication.
- Session management.
- Logout functionality.

### Product Management
- Add new products.
- View merchant-specific products.
- Store product details such as name, brand, category, and price.
- Associate products with their respective merchants.

### Dashboard
- Merchant dashboard after successful login.
- Easy navigation between product management pages.
- Responsive and user-friendly interface.

## Project Structure

```text
Merchant_Product_App_SpringMVC/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── org/dcl/merchantproductapp/
│       │       ├── config/
│       │       ├── controller/
│       │       ├── service/
│       │       ├── repository/
│       │       ├── dto/
│       │       └── ...
│       │
│       ├── resources/
│       │
│       └── webapp/
│           ├── WEB-INF/
│           │   └── views/
│           └── assets/
│               └── css/
│
├── pom.xml
└── README.md
```

## Database Configuration

1. Install and start MySQL.
2. Create the database:

```sql
CREATE DATABASE merchantproductappdb;
```

3. Configure your MySQL username and password in the project's database configuration.
4. Hibernate is configured to automatically create or update the required tables.

## How to Run the Project

**Prerequisites**
- JDK 8 or compatible configured JDK.
- Eclipse IDE.
- Apache Tomcat 9.
- MySQL Server.
- Maven.

**Steps**

1. Clone the repository:

```bash
git clone https://github.com/YOUR_USERNAME/Merchant-Product-App-SpringMVC.git
```

2. Import the project into Eclipse as an existing Maven project.

3. Update the MySQL database credentials.

4. Right-click the project and select:

```text
Run As → Maven Build
```

5. Enter the Maven goal:

```bash
clean package
```

6. Deploy the generated WAR file to Apache Tomcat 9.

7. Start the Tomcat server and access:

```text
http://localhost:8080/Merchant_Product_App_SpringMVC/
```

## Learning Outcomes

- Understanding Spring MVC architecture.
- Implementing the Controller-Service-Repository pattern.
- Configuring Spring MVC using Java-based configuration.
- Integrating Hibernate with Spring MVC.
- Performing database operations using ORM.
- Implementing session management and request handling.
- Building dynamic web pages using JSP.

## Future Enhancements

- Implement Spring Security for authentication and authorization.
- Add product update and delete functionality.
- Implement password encryption using BCrypt.
- Add search and filtering for products.
- Introduce form validation and exception handling.

## Author

**V. Vinod Kumar**

Java Full Stack Developer | Spring MVC | Hibernate | JSP | MySQL


---

If you find this project useful, feel free to explore the repository and share your feedback.
