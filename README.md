

```
# 💡 IdeaVault

### Student Project Idea & Collaboration Platform

IdeaVault is a web-based platform designed to help students **share project ideas, discover projects, find collaborators based on skills, and manage project collaboration**.

The application provides REST APIs using Spring Boot and stores application data in MySQL. A responsive HTML, CSS, and JavaScript frontend communicates with the backend through REST APIs.

---

## 🚀 Features

### 👤 User Management

- Student registration and login
- Email validation
- Password validation
- BCrypt password hashing
- Student skill information
- Duplicate email prevention

### 💡 Project Ideas

- Create project ideas
- View all project ideas
- View project details
- Search projects by title
- Filter projects by domain
- Search projects by required skills
- View projects created by a specific student

### 🤝 Collaboration

- Send join requests to projects
- View join requests
- Accept join requests
- Reject join requests
- View personal join requests

### 🎯 Skill Matching

- Compare student skills with project requirements
- Identify matching skills
- Calculate skill match percentage

### ❤️ Project Interaction

- Like projects
- Remove likes
- Save projects
- Remove saved projects
- View saved projects

### 💬 Comments

- Add comments to projects
- View comments for a project

### 📊 Project Dashboard

- View projects created by the logged-in student
- View saved projects
- View join requests
- Update project status

### 🎨 User Interface

- Responsive design
- Navigation bar
- Project cards
- Forms with validation feedback
- Mobile-friendly layout
- Dashboard interface

---

## 🛠️ Technology Stack

### Backend

- Java
- Spring Boot
- Spring Data JPA
- Spring Security
- Hibernate
- REST APIs

### Frontend

- HTML5
- CSS3
- JavaScript

### Database

- MySQL

### Tools

- IntelliJ IDEA
- MySQL Workbench
- Gradle
- Git / GitHub

---

## 🏗️ Project Architecture

The backend follows a layered architecture:

```text

Frontend
   │
   │ HTTP Requests
   ▼
Controller Layer
   │
   ▼
Service Layer
   │
   ▼
Repository Layer
   │
   ▼
MySQL Database
```

### Main Backend Layers

```text

Controller
    ↓
Service
    ↓
Repository
    ↓
Entity
    ↓
MySQL
```

### Controllers

* `UserController`
* `IdeaController`
* `JoinRequestController`
* `SkillMatchingController`
* `CommentController`
* `ProjectInteractionController`

### Services

* `UserService`
* `IdeaService`
* `JoinRequestService`
* `SkillMatchingService`
* `CommentService`
* `ProjectInteractionService`

---

## 🗄️ Main Database Entities

### User

Stores student information.

```
id
name
email
password
skills
role
```

### ProjectIdea

Stores project information.

```
id
title
description
domain
requiredSkills
status
createdBy
```

### JoinRequest

Stores requests from students who want to join projects.

```text
id
ideaId
studentName
studentEmail
message
status
```

### Comment

Stores comments posted on project ideas.

```text
id
ideaId
studentName
studentEmail
content
```

### ProjectInteraction

Stores project likes and saved-project information.

```text
id
ideaId
userId
liked
saved
```

---

## 🔌 REST API Overview

### User APIs

```text
POST /api/users/register
POST /api/users/login
```

### Project APIs

```text
GET  /api/ideas
POST /api/ideas
GET  /api/ideas/{id}
GET  /api/ideas/search?title={title}
GET  /api/ideas/domain/{domain}
GET  /api/ideas/skill/{skill}
GET  /api/ideas/user/{userId}
PUT  /api/ideas/{id}/status?status={status}
```

### Join Request APIs

```text
POST /api/join-requests
GET  /api/join-requests
GET  /api/join-requests/idea/{ideaId}
GET  /api/join-requests/user?email={email}
PUT  /api/join-requests/{id}/accept
PUT  /api/join-requests/{id}/reject
```

### Skill Matching API

```text
GET /api/matching
```

Example:

```text
/api/matching?studentSkills=Java,Python&requiredSkills=Java,MySQL
```

### Comment APIs

```text
POST /api/comments
GET  /api/comments/idea/{ideaId}
```

### Like / Save APIs

```text
PUT /api/interactions/like
PUT /api/interactions/save
GET  /api/interactions
GET  /api/interactions/saved/{userId}
```

---

## 🎯 Skill Matching Logic

IdeaVault compares the skills provided by a student with the skills required by a project.

For example:

```text
Student Skills:
Java, Python, Spring Boot

Required Skills:
Java, Spring Boot, MySQL
```

Matching skills:

```text
Java
Spring Boot
```

The match percentage is calculated based on the number of required skills that match the student's skills.

```text
Match Percentage =
(Number of Matching Skills / Number of Required Skills) × 100
```

Example:

```text
2 / 3 × 100 = 66.67%
```

---

## 🔐 Validation & Password Security

The application uses Jakarta Bean Validation for user registration.

Examples of validation include:

* Name cannot be empty
* Email must have a valid format
* Password must contain at least 6 characters

Passwords are stored using **BCrypt hashing** instead of storing the original password.

The application also includes a global exception handler to return meaningful validation errors to the frontend.

> Note: The current project uses BCrypt password hashing and a custom login flow. Full Spring Security authentication and authorization can be added as a future enhancement.

---

## 🖥️ How to Run

### 1. Clone the repository

```bash
git clone <YOUR_GITHUB_REPOSITORY_URL>
```

### 2. Open the project

Open the project in IntelliJ IDEA.

### 3. Configure MySQL

Create the database:

```sql
CREATE DATABASE ideavault;
```

### 4. Configure application properties

Open:

```text
src/main/resources/application.properties
```

Update the MySQL configuration:

```properties
spring.application.name=ideavault

spring.datasource.url=jdbc:mysql://localhost:3306/ideavault
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

### 5. Run the application

On Windows:

```cmd
gradlew bootRun
```

The application runs at:

```text
http://localhost:8080/
```

---

## 🔄 Example Collaboration Workflow

A typical IdeaVault workflow is:

```text
Student registers
       ↓
Creates a project idea
       ↓
Other students discover the project
       ↓
Student checks skill compatibility
       ↓
Student likes / saves project
       ↓
Student sends join request
       ↓
Project owner reviews request
       ↓
Owner accepts or rejects request
       ↓
Students collaborate through comments
       ↓
Project status is updated
```

---

## 📌 Demo Projects

The application can be demonstrated using sample student projects such as:

* Smart Campus Navigation
* AI Waste Detection System
* Student Skill Exchange Platform
* Healthcare Appointment Assistant

These projects demonstrate different domains and skill requirements.

---

## 🧪 Testing

The application was manually tested for:

* User registration
* User login
* Project creation
* Project search
* Project filtering
* Skill matching
* Like functionality
* Save functionality
* Comments
* Join requests
* Accept/reject functionality
* Dashboard
* Project status updates
* MySQL data persistence
* Responsive UI

---

## 🔮 Future Enhancements

Possible future improvements include:

* Full Spring Security authentication and authorization
* Role-based access control
* JWT-based authentication
* Project team management
* Email notifications
* Advanced project recommendation
* Profile management
* Project file sharing
* Pagination
* Improved search and filtering
* Deployment to a cloud platform

---

## 👩‍💻 Author

**Kiruthika L**

Student Developer | Java | Spring Boot | MySQL | Web Development

```

