# Training Institute Scheduling System

A complete microservices-based application for managing a training institute's schedule, courses, and enrollments.

## Architecture
- **Auth Service**: User management (JWT).
- **Course Service**: Manage courses/modules.
- **Scheduling Service**: Manage weekly schedules/slots.
- **Enrollment Service**: Student enrollments.
- **Timetable Service**: Aggregates data for students.
- **API Gateway**: Unified entry point with JWT validation.
- **Frontend**: HTML/CSS/JS Dashboard.

## Prerequisites
- Java 21+
- Maven
- Docker (optional)

## How to Run Locally (Maven)

1.  **Build All Services**:
    ```bash
    mvn clean package -DskipTests
    ```
    (Run this in the root `training-institute-system` folder)

2.  **Start Services**:
    You need to start each service in a separate terminal or background process.
    ```bash
    java -jar api-gateway/target/*.jar &
    java -jar auth-service/target/*.jar &
    java -jar course-service/target/*.jar &
    java -jar scheduling-service/target/*.jar &
    java -jar enrollment-service/target/*.jar &
    java -jar timetable-service/target/*.jar &
    ```
    *Note: Ensure ports 8080-8085 are free.*

3.  **Access Frontend**:
    - Open `frontend/login.html` in your browser.
    - No web server needed, just file access is fine for this demo, or serve with `python -m http.server` inside `frontend` folder.

## How to Run with Docker

1.  **Build JARs**:
    ```bash
    mvn clean package -DskipTests
    ```

2.  **Run Docker Compose**:
    ```bash
    docker-compose up --build
    ```

3.  **Access**:
    - API Gateway: `http://localhost:8080`
    - Frontend: Open `frontend/login.html`.

## Testing Flow (Manual)
1.  **Register Admin**:
    - Go to `login.html`.
    - Click "Register here".
    - User: `admin`, Pass: `admin`, Role: `ADMIN`.
2.  **Login Admin**:
    - Enter credentials.
    - Redirects to `admin/dashboard.html`.
3.  **Create Course**:
    - Go to "Manage Courses". Create "Java Basics".
    - Click "Manage Modules" -> Add "Spring Boot".
4.  **Create Schedule**:
    - Go to "Manage Schedule". Create for a date.
    - Add Slot: Mon 8-11, Module ID (from courses page), Trainer ID (any number).
5.  **Enroll Student**:
    - Register a new user: `student1`, Role: `STUDENT`.
    - Go to Admin -> "Enroll Students". Enroll `student1` (ID) to Course (ID).
6.  **View Timetable**:
    - Login as `student1`.
    - View personalized timetable.

## API Documentation (Postman)
Import the collection (not included in file but described here):
- POST /api/auth/login
- GET /api/courses
- POST /api/schedules
- GET /api/timetable/student/{id}
