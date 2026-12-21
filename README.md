# Online Banking Management System

## Project Overview

The Online Banking Management System is a backend application developed using Java 21 and Spring Boot. It provides banking functionalities such as customer registration, bank account management, deposits, withdrawals, fund transfers, and transaction history.

The application follows a layered architecture to maintain clean, modular, and maintainable code.

## Technologies Used

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- RESTful APIs
- IntelliJ IDEA

## Features

- Customer Registration
- Bank Account Creation
- Secure Account Number Generation
- Deposit Money
- Withdraw Money
- Transfer Funds Between Accounts
- Check Account Balance
- View Transaction History
- REST API Development
- Database Integration with MySQL

## Project Architecture

The application follows a layered architecture:

- **Controller Layer:** Handles incoming HTTP requests and API responses.
- **Service Layer:** Contains business logic and transaction processing.
- **Repository Layer:** Handles database operations using Spring Data JPA.
- **Entity Layer:** Defines database entities.
- **DTO Layer:** Manages request and response data.
- **Security Layer:** Handles application security configuration.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/customers` | Register a customer |
| POST | `/api/accounts/customer/{customerId}` | Create a bank account |
| POST | `/api/transactions/{accountNumber}` | Perform a banking transaction |
| GET | `/api/transactions/{accountNumber}` | View account transactions |

*Verify endpoint paths against your actual controller mappings before publishing.*

## Database

MySQL is used to store customer details, bank account information, and transaction records.

### Database Configuration

Configure your database credentials using environment variables:

```properties
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

## How to Run the Project

1. Clone the repository:

```bash
git clone https://github.com/maheshdixit6458-bitthis/online-banking-system.git
```

2. Open the project in IntelliJ IDEA.

3. Configure your MySQL database and environment variables.

4. Build the project:

```bash
mvn clean install
```

5. Run the Spring Boot application:

```bash
mvn spring-boot:run
```

## Future Enhancements

- Frontend integration using React.
- Automated unit and integration testing.
- Improved authentication and role-based authorization.
- Email and SMS notifications.
- Enhanced account statements and reporting.

## Author

**Max**

GitHub: https://github.com/maheshdixit6458-bitthis
