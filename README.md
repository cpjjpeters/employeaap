# Employee Management Application (employeaap)

A Spring Boot REST API application for managing employee data with MySQL/H2 database integration.
Read the full article and tutorial here:
https://www.geeksforgeeks.org/java/spring-boot-microservices-communication-using-resttemplate-with-example/

## Project Structure

```
employeaap/
├── src/main/java/com/gfg/employeaap/
│   ├── entity/
│   │   └── Employee.java              # Employee JPA entity
│   ├── repository/
│   │   └── EmployeeRepo.java          # Employee repository interface
│   ├── response/
│   │   └── EmployeeResponse.java      # API response wrapper
│   ├── service/
│   │   └── EmployeeService.java       # Business logic layer
│   ├── controller/
│   │   └── EmployeeController.java    # REST API endpoints
│   ├── configuration/
│   │   └── EmployeeConfig.java        # Configuration and sample data
│   └── EmployeaapApplication.java     # Main application class
├── src/main/resources/
│   ├── application.properties         # MySQL configuration
│   └── application-h2.properties     # H2 configuration
└── pom.xml                           # Maven dependencies
```

## Technologies Used

- **Java 17**
- **Spring Boot 3.1.5**
- **Spring Data JPA**
- **Spring Web**
- **MySQL 8.0** / **H2 Database** (for testing)
- **Maven**
- **Spring Boot DevTools**

## Database Schema

The application creates an `employee` table with the following fields:

- `id` (Long) - Primary Key, Auto-generated
- `name` (String) - Employee's full name
- `email` (String) - Unique email address
- `age` (Integer) - Employee's age

## API Endpoints

### Employee CRUD Operations

- **GET** `/api/employees` - Get all employees
- **GET** `/api/employees/{id}` - Get employee by ID
- **POST** `/api/employees` - Create new employee
- **PUT** `/api/employees/{id}` - Update employee
- **DELETE** `/api/employees/{id}` - Delete employee

### Search and Filter Operations

- **GET** `/api/employees/email/{email}` - Get employee by email
- **GET** `/api/employees/age/{age}` - Get employees by age
- **GET** `/api/employees/search?name={name}` - Search employees by name

### Statistics

- **GET** `/api/employees/count` - Get total employee count

## Configuration

### Database Configuration

#### Option 1: MySQL Database (Production)
The application uses environment variables for MySQL configuration:

```properties
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD:}
```

#### Option 2: H2 Database (Testing)
For testing, use the H2 profile which requires no setup:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=h2
```

### Prerequisites

**For H2 (Testing):**
1. **Java 17** installed
2. **Maven** for dependency management

**For MySQL (Production):**
1. **Java 17** installed
2. **MySQL 8.0** running on localhost:3306
3. **Maven** for dependency management

## Running the Application

1. **Navigate to the project directory:**
   ```bash
   cd ~/IdeaProjects/employeaap
   ```

2. **Choose your database option:**

   **Option A: H2 Database (Easiest - for testing)**
   ```bash
   mvn spring-boot:run -Dspring-boot.run.profiles=h2
   ```

   **Option B: MySQL Database (for production)**
   ```bash
   # Set your MySQL password
   export DB_PASSWORD="your_mysql_password"
   mvn spring-boot:run
   
   # OR run in one command
   DB_PASSWORD="your_mysql_password" mvn spring-boot:run
   ```

3. **Access the API:**
   - Base URL: `http://localhost:8080`
   - API endpoints: `http://localhost:8080/api/employees`
   - H2 Console (if using H2): `http://localhost:8080/h2-console`

## Sample Data

The application automatically creates sample employee data on startup:

- John Doe (age: 30, email: john.doe@example.com)
- Jane Smith (age: 25, email: jane.smith@example.com)
- Mike Johnson (age: 28, email: mike.johnson@example.com)
- Sarah Williams (age: 32, email: sarah.williams@example.com)
- David Brown (age: 35, email: david.brown@example.com)

## Example API Calls

### Create Employee
```bash
curl -X POST http://localhost:8080/api/employees \\
  -H "Content-Type: application/json" \\
  -d '{
    "name": "Alice Johnson",
    "email": "alice.johnson@example.com",
    "age": 29
  }'
```

### Get All Employees
```bash
curl http://localhost:8080/api/employees
```

### Get Employee by ID
```bash
curl http://localhost:8080/api/employees/1
```

### Get Employee by Email
```bash
curl http://localhost:8080/api/employees/email/john.doe@example.com
```

### Get Employees by Age
```bash
curl http://localhost:8080/api/employees/age/30
```

### Search Employees by Name
```bash
curl http://localhost:8080/api/employees/search?name=John
```

### Update Employee
```bash
curl -X PUT http://localhost:8080/api/employees/1 \\
  -H "Content-Type: application/json" \\
  -d '{
    "name": "John Doe Updated",
    "email": "john.doe.updated@example.com",
    "age": 31
  }'
```

### Delete Employee
```bash
curl -X DELETE http://localhost:8080/api/employees/1
```

## Response Format

All API responses follow this format:

```json
{
  "success": true,
  "message": "Operation successful",
  "data": { ... },
  "errors": null,
  "timestamp": 1693123456789
}
```

## Error Handling

The application includes comprehensive error handling with appropriate HTTP status codes and descriptive error messages.

## H2 Database Console

When running with H2 profile, you can access the database console:

- **URL**: `http://localhost:8080/h2-console`
- **JDBC URL**: `jdbc:h2:mem:employeedb`
- **Username**: `sa`
- **Password**: (leave empty)

## Development Features

- **Hot reloading** with Spring Boot DevTools
- **SQL logging** for debugging
- **CORS** enabled for frontend integration
- **Comprehensive validation** and error handling
- **H2 Console** for database inspection during testing
- **Environment variable configuration** for secure credentials

## License

This project is created for educational purposes.