Airline Booking System

A full-stack Airline Booking Application developed using Java, Spring Boot, and MySQL. 
The application provides separate Admin and User panels to manage flight operations and simplify the flight booking process.

Features

👤 User Panel
- User Registration and Login
- Browse Available Flights
- Search Flights
- Book Flight Tickets
- Manage Bookings
- View Booking Details

🔐 Admin Panel
- Admin Authentication
- Add, Update, and Delete Flights
- Manage Flight Details
- View All Bookings
- Manage Users
- Monitor Booking Operations

🛠️ Tech Stack

| Technology       | Purpose |

| Java             | Backend Programming |
| Spring Boot      |Backend Framework |
| Spring Data JPA  | Database Operations |
| MySQL            | Database |
| REST APIs        | Client-Server Communication |
| Maven            | Dependency Management |
| React            | Frontend |

🏗️ Architecture

The application follows a layered architecture:

- **Controller Layer:** Handles HTTP requests and REST APIs.
- **Service Layer:** Contains business logic.
- **Repository Layer:** Handles database operations.
- **Entity Layer:** Maps Java objects to database tables.
- **DTO Layer:** Transfers data between application layers.

⚙️ Installation & Setup

1. Clone the repository:

   ```bash
   git clone <your-repository-url>
   ```

2. Open the project in IntelliJ IDEA or your preferred IDE.

3. Configure MySQL database in `application.properties`:

   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/flightdb
   spring.datasource.username=YOUR_USERNAME
   spring.datasource.password=YOUR_PASSWORD
   ```

4. Make sure MySQL is running.

5. Build and run the Spring Boot application:

   ```bash
   mvn spring-boot:run
   ```

6. Access the application through your configured frontend.

🎯 Project Objective

To develop a full-stack airline booking system that provides efficient flight management, 
secure user authentication, REST API integration, and streamlined ticket booking through separate Admin and User panels.

👨‍💻 Developer

Developed as a full-stack development project using Java Spring Boot and React.
