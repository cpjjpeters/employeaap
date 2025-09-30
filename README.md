# Employee Management Application (employeaap)

A Spring Boot REST API application for managing employee data with MySQL database integration.

## Project Structure

```
employeaap/
├── src/main/java/com/gfg/employeapp/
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
│   └── application.properties         # Application configuration
└── pom.xml                           # Maven dependencies
```

## Technologies Used

- **Java 17**
- **Spring Boot 3.1.5**
- **Spring Data JPA**
- **Spring Web**
- **MySQL 8.0**
- **Maven**
- **Spring Boot DevTools**

## Database Schema

The application creates an `employee` table with the following fields:

- `id` (Long) - Primary Key, Auto-generated
- `first_name` (String) - Employee's first name
- `last_name` (String) - Employee's last name
- `email` (String) - Unique email address
- `phone_number` (String) - Contact number
- `hire_date` (Date) - Date of joining
- `salary` (Double) - Employee salary
- `department` (String) - Department name

## API Endpoints

### Employee CRUD Operations

- **GET** `/api/employees` - Get all employees
- **GET** `/api/employees/{id}` - Get employee by ID
- **POST** `/api/employees` - Create new employee
- **PUT** `/api/employees/{id}` - Update employee
- **DELETE** `/api/employees/{id}` - Delete employee

### Search and Filter Operations

- **GET** `/api/employees/email/{email}` - Get employee by email
- **GET** `/api/employees/department/{department}` - Get employees by department
- **GET** `/api/employees/search?name={name}` - Search employees by name
- **GET** `/api/employees/salary-range?minSalary={min}&maxSalary={max}` - Get employees by salary range

### Statistics

- **GET** `/api/employees/count` - Get total employee count
- **GET** `/api/employees/count/department/{department}` - Get employee count by department

## Configuration

### Database Configuration

Update `src/main/resources/application.properties` with your MySQL configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employeedb?createDatabaseIfNotExist=true
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### Prerequisites

1. **Java 17** installed
2. **MySQL 8.0** running on localhost:3306
3. **Maven** for dependency management

## Running the Application

1. **Clone or navigate to the project directory:**
   ```bash
   cd ~/IdeaProjects/employeaap
   ```

2. **Start MySQL server** and ensure it's running on port 3306

3. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the API:**
   - Base URL: `http://localhost:8080`
   - API endpoints: `http://localhost:8080/api/employees`

## Sample Data

The application automatically creates sample employee data on startup:

- John Doe (Engineering)
- Jane Smith (Engineering) 
- Mike Johnson (Marketing)
- Sarah Williams (HR)
- David Brown (Finance)

## Example API Calls

### Create Employee
```bash
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Alice",
    "lastName": "Johnson",
    "email": "alice.johnson@example.com",
    "phoneNumber": "+1-555-0123",
    "hireDate": "2023-01-15",
    "salary": 72000.0,
    "department": "Engineering"
  }'
```

### Get All Employees
```bash
curl http://localhost:8080/api/employees
```

### Search Employees by Name
```bash
curl http://localhost:8080/api/employees/search?name=John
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

## Development Features

- **Hot reloading** with Spring Boot DevTools
- **SQL logging** for debugging
- **CORS** enabled for frontend integration
- **Comprehensive validation** and error handling

## License

This project is created for educational purposes.