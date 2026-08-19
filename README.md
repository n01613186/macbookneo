# MacBook Neo

MacBook Neo is a Spring Boot web application created for CPAN-228 Web Application Development.

The application offers a listing of MacBook configurations, which allows users to explore items, filter and sort the catalog, check out product information, as well as add new MacBook products using authorized form.

## Deliverable 1 Features

- Responsive home page
- About page
- MacBook Buying Guide
- MacBook product catalog
- Add MacBook form
- Server-side form validation
- Product details page
- H2 database persistence
- Spring Data JPA
- Generated product IDs
- Automatic creation timestamps
- Filtering by product category
- Filtering by chip
- Sorting by name
- Sorting by price
- Sorting by date added
- Ascending and descending sorting
- Server-side pagination
- Sample data loaded from `data.sql`
- Bootstrap responsive styling

## Technologies Used

- Java
- Spring Boot
- Spring MVC
- Thymeleaf
- Spring Data JPA
- H2 Database
- Jakarta Validation
- Bootstrap 5
- Maven

## Running the Application

### Requirements

- Java 21
- Maven, or use the included Maven Wrapper

### Start the Application

On macOS or Linux:

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

Then open:

```text
http://localhost:8080
```

## Deliverable 2 Features

- User registration
- Custom login page
- Login and logout functionality
- BCrypt password encoding
- Database-backed user accounts
- Spring Security authentication
- Role-based authorization
- CUSTOMER role
- STAFF role
- ADMIN role
- Protected Add MacBook page
- Admin-only dashboard
- Admin product editing
- Admin product deletion
- Admin user listing
- Logged-in username displayed in the navigation bar
- Helpful message for incorrect login credentials

## User Roles

### CUSTOMER

CUSTOMER users can:

- Browse the MacBook catalog
- View product details

CUSTOMER users cannot:

- Add new products
- Access the admin dashboard
- Edit or delete products

### STAFF

STAFF users can:

- Browse the MacBook catalog
- View product details
- Add new MacBook products

STAFF users cannot:

- Access the admin dashboard
- Edit or delete products

### ADMIN

ADMIN users can:

- Browse the MacBook catalog
- Add new MacBook products
- Access the admin dashboard
- View registered users
- Edit products
- Delete products

## Demo Accounts

For testing purposes, the program automatically generates ADMIN and STAFF accounts.

### ADMIN

```text
Username: admin
Password: Admin123!
```

### STAFF

```text
Username: staff
Password: Staff123!
```

CUSTOMER accounts can be created through the registration page.

All passwords are protected by encryption with BCrypt before being stored in the database.

## Main Application Pages

```text
/                  Home
/products          MacBook catalog
/products/new      Add MacBook
/about             About
/buying-guide      Buying Guide
/register          Registration
/login             Login
/admin             Admin Dashboard
```

## Database

The application supports different database environments using Spring profiles.

### Development Database

The `dev` profile uses an in-memory H2 database.

Sample product data is loaded from:

```text
src/main/resources/data.sql
```

The H2 console is available at:

```text
http://localhost:8080/h2-console
```

Database connection:

```text
JDBC URL: jdbc:h2:mem:macbookneo
Username: sa
Password: leave blank
```

### Production Database

The `prod` profile uses a persistent MySQL database.

The MySQL database is:

```text
macbookneo
```

## Additional Technologies Used for Deliverable 2

- Spring Security
- BCrypt Password Encoder
- Spring Security UserDetails
- Role-based access control

## Contributions

The project was built in stages with Git and GitHub.

Development work includes:

- Front-end and Bootstrap pages
- Product database integration
- Product filtering, sorting, and pagination
- Form validation
- User registration
- Authentication and authorization
- Role-based security
- Admin product management
- Testing and documentation

## GitHub Repository

```text
https://github.com/n01613186/macbookneo
```

## Deliverable 3 Features

- YAML-based application configuration
- Multiple Spring profiles
- Development profile using H2
- Production profile using MySQL
- Profile switching without changing Java code
- Environment variables used for MySQL credentials
- Separate configuration files for development and production

## Configuration Files

The application now uses YAML configuration files instead of `application.properties`.

```text
src/main/resources/
├── application.yml
├── application-dev.yml
└── application-prod.yml
```

`application.yml` contains the common application settings.

`application-dev.yml` contains the development settings using H2.

`application-prod.yml` contains the production settings using MySQL.

## Development Profile

The development profile uses the in-memory H2 database.

Run the application with:

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

Then open:

```text
http://localhost:8080
```

The H2 console is available at:

```text
http://localhost:8080/h2-console
```

Use:

```text
JDBC URL: jdbc:h2:mem:macbookneo
Username: sa
Password: leave blank
```

## Production Profile

The production profile uses MySQL.

Create the MySQL database:

```sql
CREATE DATABASE macbookneo;
```

Set the database environment variables before running the application:

```bash
export DB_USERNAME=root
export DB_PASSWORD='your_mysql_password'
export DB_NAME=macbookneo
```

The production configuration can use these environment variables:

```text
DB_HOST
DB_PORT
DB_NAME
DB_USERNAME
DB_PASSWORD
```

Run the application with the production profile:

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=prod
```

The production profile connects to:

```text
jdbc:mysql://localhost:3306/macbookneo
```

The MySQL username and password are provided through environment variables instead of being hard-coded in the Java source code.

## Switching Profiles

The application can switch between environments without changing Java source code.

Development:

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

Production:

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=prod
```

## Disclaimer

MacBook Neo is an unauthorized academic project designed for a web application development class.

This project is not associated or has been authorized by Apple Inc.