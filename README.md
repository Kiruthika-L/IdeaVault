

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

### Prerequisites

| Tool | Version | Notes |
|------|---------|-------|
| JDK | 21 | Required by the Gradle toolchain in `build.gradle` |
| MySQL | 8.x | Must be running on `localhost:3306` |
| Git | any recent version | |

Gradle does not need to be installed separately: the project ships with the Gradle wrapper (`gradlew` / `gradlew.bat`), which downloads the correct Gradle version on first use.

Check your Java version:

```bash
java -version
```

### 1. Clone the repository

```bash
git clone https://github.com/Kiruthika-L/IdeaVault.git
cd IdeaVault
```

### 2. Create the MySQL database

Log in to MySQL (for example with `mysql -u root -p` or MySQL Workbench) and run:

```sql
CREATE DATABASE ideavault;
```

The tables are created automatically on first start-up (`spring.jpa.hibernate.ddl-auto=update`).

### 3. Provide the database password

`src/main/resources/application.properties` connects to `jdbc:mysql://localhost:3306/ideavault` as user `root` and reads the password from the **`DB_PASSWORD` environment variable**:

```properties
spring.datasource.password=${DB_PASSWORD}
```

You do not need to (and should not) write your password into this file. Set the variable in the terminal you will start the application from:

Linux / macOS (bash, zsh):

```bash
export DB_PASSWORD='your_mysql_password'
```

Windows PowerShell:

```powershell
$env:DB_PASSWORD = "your_mysql_password"
```

Windows Command Prompt:

```cmd
set DB_PASSWORD=your_mysql_password
```

In IntelliJ IDEA, add `DB_PASSWORD=your_mysql_password` under **Run → Edit Configurations… → Environment variables** for the `IdeavaultApplication` run configuration.

If `DB_PASSWORD` is not set, Spring does not substitute a value, so MySQL rejects the connection and the application fails to start with an `Access denied for user 'root'@'localhost'` error.

### 4. Run the application

Linux / macOS:

```bash
./gradlew bootRun
```

Windows:

```cmd
gradlew.bat bootRun
```

Alternatively, open the project in IntelliJ IDEA and run `IdeavaultApplication`.

Once started, open:

```text
http://localhost:8080/
```

You can confirm the API is responding with:

```bash
curl http://localhost:8080/api/ideas/hello
```

### 5. Build a runnable JAR (optional)

```bash
./gradlew bootJar
java -jar build/libs/ideavault-0.0.1-SNAPSHOT.jar
```

`DB_PASSWORD` must also be set when running the JAR.

### Troubleshooting

| Problem | Fix |
|---------|-----|
| `./gradlew: Permission denied` (Linux / macOS) | Run `chmod +x gradlew` once |
| `Access denied for user 'root'@'localhost'` | Make sure `DB_PASSWORD` is set (step 3) in the same terminal or run configuration, and that it matches your MySQL root password |
| `Communications link failure` | Make sure MySQL is running on port 3306 |
| `Unknown database 'ideavault'` | Create the database (step 2) |
| Toolchain error mentioning Java 21 | Install JDK 21 and make sure `JAVA_HOME` points to it |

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

### Running the automated tests

```bash
./gradlew test        # Linux / macOS
gradlew.bat test      # Windows
```

The existing `IdeavaultApplicationTests.contextLoads` test starts the full Spring context, so it needs the same setup as running the application: MySQL running on `localhost:3306`, the `ideavault` database created, and `DB_PASSWORD` set. Without them the test fails with `Communications link failure` or `Access denied`.

The HTML test report is written to `build/reports/tests/test/index.html`.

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

