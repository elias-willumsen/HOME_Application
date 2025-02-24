[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/fcBMQdAa)
# idatx1005

# **HOME Application**

## **Overview**
The HOME application is a Java-based project designed to simplify the management of household tasks. Developed using JavaFX and Scene Builder, the application provides an intuitive user interface for managing features such as to-do lists.

This project is part of NTNU's course in **Systemutvikling** (idatx1005), the course aims to improve practices in software development, documentation and project developments in teams. 

---

## **Features**
- **To-Do List Management**: Create, edit, and organize household tasks with deadlines.
- **User-Friendly Interface**: A clean and intuitive UI built using JavaFX and Scene Builder.
- **Data Persistence**: Save and load household data for continued use.

---

## **Technology Stack**
- **Programming Language**: Java (JDK 17+ recommended)
- **Framework**: JavaFX for UI
- **Tools**:
  - Scene Builder for designing the UI
  - Maven for project management and dependency handling
  - Git/GitHub for version control

---

---

## **Installation and Setup**
### **Prerequisites**
- Install [Java JDK](https://www.oracle.com/java/technologies/javase-downloads.html) (version 17 or later).
- Install [JavaFX SDK](https://openjfx.io/).
- Install [Scene Builder](https://gluonhq.com/products/scene-builder/).
- Install an IDE (e.g., IntelliJ IDEA or Eclipse) with Maven support.

### **Steps to Run the Project**
1. Clone this repository:
   ```bash
   git clone https://github.com/NTNU-IDI/semester-project-2025-idatt1005_2025_group_16.git
   ```
2. Open the project in your IDE.
3. Configure JavaFX 
4. Build the project using Maven
   ```bash
   mvn clean install
   ```
5. Download and configure Docker Desktop, as the application uses a MySQL database.
6. Configure Docker Compose on the IDE to run the database locally.
    - MYSQL_DATABASE: idatt1005-team16-db 
    - MYSQL_USER: user 
    - MYSQL_PASSWORD: password 
    - MYSQL_ROOT_PASSWORD: rootpassword 
    - ports:
        - "3306:3306"
7. Start database with "docker compose up -d" in the terminal.
8. Run the application with "mvn javafx:run" in the terminal.

## **Team members**
- Oleander Tengesdal
- Elias André Willumsen
- Trym Olaf Huneide Pedersen
- Kasper Schjølberg Eriksen




