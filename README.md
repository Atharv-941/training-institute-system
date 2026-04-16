🗓️ Training Institute Scheduling System
A comprehensive management platform designed to streamline the operations of a professional training institute. This system focuses on optimizing the allocation of resources, scheduling batches, and managing the interactions between trainers and students.

🚀 Project Overview
Managing a training institute involves juggling multiple technologies, trainers, and classrooms. This application provides a centralized dashboard to prevent scheduling conflicts, track batch progress, and manage student enrollments effectively.

🛠️ Tech Stack
Backend: Java, Spring Boot, Spring Data JPA

Database: MySQL

Frontend: HTML5, CSS3, JavaScript (or React if applicable)

Authentication: Session-based or JWT (Role-based access)

✨ Key Features
👤 Admin Module
Course Management: Define various technology tracks (e.g., Fullstack Java, Python Data Science).

Trainer Allocation: Assign trainers to specific subjects based on expertise.

Batch Scheduling: Create and manage batch timings, start dates, and end dates.

Conflict Detection: (Optional/Highlight if implemented) Prevents double-booking a trainer or a classroom for the same time slot.

👨‍🏫 Trainer Module
My Schedule: View assigned batches and upcoming sessions.

Student List: Access records of students enrolled in their specific batches.

🎓 Student Module
Enrollment: View available courses and batches.

Personal Timetable: Track their daily session timings and course modules.

🏗️ Database Design
The system relies on a relational model to ensure data consistency:

Batches Table: Links Courses, Trainers, and Timings.

Enrollments Table: Manages the Many-to-Many relationship between Students and Batches.

Users Table: Role-based storage for Admin, Trainer, and Student credentials.

### 📁 Project Structure

```plaintext
├── backend
│   ├── src/main/java/com/institute/system
│   │   ├── controller
│   │   ├── entity
│   │   ├── repository
│   │   └── service
│   └── src/main/resources/application.properties
└── frontend
    ├── public/
    └── src/
⚙️ How to Run
Database: Create a MySQL database named training_institute_db.

Configuration: Update application.properties with your local database username and password.

Launch: Run the Spring Boot application via your IDE or terminal using mvn spring-boot:run.

Access: Open your browser and navigate to http://localhost:8080.
