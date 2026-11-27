# E-Commerce Backend

A RESTful E-Commerce Backend application developed using **Java, Spring Boot, Spring Data JPA, MySQL, and Spring Security with JWT authentication**.

## Technologies Used

- Java 21
- Spring Boot 4.0.10
- Spring Data JPA
- Spring Security
- JWT (JSON Web Token)
- MySQL
- Maven
- Postman
- IntelliJ IDEA

## Features

### 1. User Management
- User registration
- User login
- Password encryption using BCrypt
- JWT token generation
- Duplicate email validation

### 2. Category Management
- Add a category
- View all categories
- Update a category
- Delete a category

### 3. Product Management
- Add a product
- View all products
- Update product details
- Delete a product
- Associate products with categories

## Project Structure

```text
ecommerce/
├── src/
│   └── main/
│       ├── java/com/shop/ecommerce/
│       │   ├── controller/
│       │   ├── model/
│       │   ├── repository/
│       │   ├── security/
│       │   └── EcommerceApplication.java
│       └── resources/
│           └── application.properties
├── pom.xml
└── README.md
```

## Database Configuration

1. Create a MySQL database named `ecommerce_db`.
2. Configure your MySQL credentials in `application.properties`.

```properties
spring.application.name=ecommerce
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_db
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
server.port=8080
```

**Note:** Replace `YOUR_MYSQL_PASSWORD` with your local MySQL password. Do not upload your actual database password or secret keys to GitHub.

## Running the Application

1. Clone the repository:

```bash
git clone https://github.com/BIDHISHA10/ecommerce-backend.git
```

2. Open the project in IntelliJ IDEA or VS Code.

3. Configure the MySQL database.

4. Build the project:

```bash
mvn clean install
```

5. Run the application using:

```bash
mvn spring-boot:run
```

The application runs at:

`http://localhost:8080`

## API Endpoints

### User APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/users/register` | Register a new user |
| POST | `/api/users/login` | Login and generate JWT token |

### Category APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/categories` | Get all categories |
| POST | `/api/categories` | Add a category |
| PUT | `/api/categories/{id}` | Update a category |
| DELETE | `/api/categories/{id}` | Delete a category |

### Product APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/products` | Get all products |
| POST | `/api/products` | Add a product |
| PUT | `/api/products/{id}` | Update a product |
| DELETE | `/api/products/{id}` | Delete a product |

## Testing

The REST API endpoints were tested using **Postman**, including:

- User registration and login
- JWT token generation
- Product CRUD operations
- Category CRUD operations
- MySQL database integration

## Author

**Bidhisha Gogineni**

GitHub: [BIDHISHA10](https://github.com/BIDHISHA10)

## License

This project is developed for learning and educational purposes.
