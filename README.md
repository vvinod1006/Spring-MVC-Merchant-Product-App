# MerchantHub – Spring MVC + JSP + Hibernate

This is the migrated version of the supplied Merchant Product Management project. The JSP screens and styling are retained while the Servlet-based request handling has been replaced with Spring MVC.

## Technology stack
- Java 8+
- Spring MVC 5.3.39 (annotation-based configuration)
- JSP + JSTL + Bootstrap 5
- Hibernate ORM 5.6.15
- MySQL 8
- Maven WAR project; deploy on Apache Tomcat 9

## Architecture
Browser/JSP → `DispatcherServlet` (registered by `WebAppInitializer`) → Controller → Service → Repository → Hibernate `SessionFactory` → MySQL.

## Features
- Merchant registration with required-field, phone, password-length and duplicate email/phone validation
- Merchant login and HTTP session management
- Protected dashboard, product inventory and add-product pages
- Merchant-specific product listing
- Logout

## Setup
1. Install JDK 8 or later, Maven, MySQL 8 and Apache Tomcat 9. This project uses the `javax.servlet` namespace, so use Tomcat 9 (not Tomcat 10/11).
2. Start MySQL and ensure the database user has permission to create/use `merchantproductappdb`.
3. Open `src/main/java/org/dcl/merchantproductapp/config/RootConfig.java` and update `setUsername` and `setPassword` to match your local MySQL credentials. Defaults are `root` / `admin`, matching the supplied project's persistence configuration.
4. Build from the project root: `mvn clean package`.
5. Copy `target/Merchant_Product_App_SpringMVC.war` into Tomcat 9's `webapps` folder and start Tomcat.
6. Open `http://localhost:8080/Merchant_Product_App_SpringMVC/`.

Hibernate is configured with `hbm2ddl.auto=update`; it creates/updates the `merchant` and `product` tables on first startup. Existing tables with the same entity/table names are retained where compatible. Back up existing data before testing schema changes.

## Eclipse import
Use **File → Import → Existing Maven Projects**, select this folder, then run **Maven → Update Project**. Configure a Tomcat 9 server in Eclipse and add the project.

## Important security note
To preserve the original application's login behavior and keep the migration straightforward, this version still stores passwords as plain text, as the supplied project did. For production, replace this with BCrypt password hashing and add CSRF protection, server-side authorization filters/interceptors, and stronger validation.
