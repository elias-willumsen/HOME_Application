[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/fcBMQdAa)
# idatt1005

# **HOME Application**

## **Overview**
The HOME application is a Java-based project designed to simplify the management of household tasks. Developed using JavaFX for UI and Maven as build system, the application provides an intuitive user interface for managing features such as distribution of tasks among users.

This project is part of NTNU's course in **Systemutvikling** (idatt1005), the course aims to improve practices in software development, documentation and project developments in teams. 

---

## **Features**
- **To-Do List Management**: Create, edit, and organize household tasks with deadlines. Can be shown by selected week.
- **User-Friendly Interface**: A clean and intuitive UI built using JavaFX.
- **Progress**: Progress tracking for tasks, both individual and overall. Shown as a checklist. Users have to check off tasks to show that they are done.
- **User registration**: Sign up and use your credentials to log in.
- **Task swap**: Request to send your assigned task to another user. The other user can either accept or decline the request.
- **Edit tasks**: Add, remove or edit tasks. Tasks will be automatically assigned.
- **Automatic task assignment**: Tasks are automatically assigned to users based on task difficulty and how much users have done.
- **Recurring tasks** Tasks can be set to repeat with a specified interval of days. Recurring tasks will be distributed once every week.
- **Setting**: Toggle dark mode on or off, select font, or set font size.

---

## **Technology Stack**
- **Programming Language**: Java (JDK 21)
- **Framework**: JavaFX for UI
- **Tools**:
  - Maven for project management and dependency handling
  - Git/GitHub for version control

---

## **Installation and Setup**
### **Prerequisites**
- Install [Java JDK](https://www.oracle.com/java/technologies/javase-downloads.html) (version 21 or later).
- Install [Scene Builder](https://gluonhq.com/products/scene-builder/).
- Install an IDE (e.g., IntelliJ IDEA or Eclipse) with Maven support.

### **Steps to Run the Project**
1. Clone this repository:
   ```bash
   git clone https://github.com/NTNU-IDI/semester-project-2025-idatt1005_2025_group_16.git
   ```
2. Open the project in your IDE.
3. Build the project using Maven
   ```bash
   mvn clean install
   ```
4. Run the application with "mvn javafx:run" in the terminal.

## **Requirements**
- The database is running on NTNU's network. This requires you to be on the NTNU network or connect via a VPN to be able to use the application. 

## **Team members**
- Oleander Tengesdal
- Elias André Willumsen
- Trym Olaf Huneide Pedersen





