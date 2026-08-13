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
./mvnw spring-boot:run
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

The application uses an H2 file database for persistent storage.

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
JDBC URL: jdbc:h2:file:./data/macbookneo
Username: sa
Password: leave blank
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

## Disclaimer

MacBook Neo is an unauthorized academic project designed for a web application 
development class.

This project is not associated or has been authorized by Apple Inc.