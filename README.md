# Hospital Management System

## Description
The Hospital Management System is a desktop-based application developed using Java Swing and Object-Oriented Programming (OOP) principles[cite: 3]. This project aims to simplify hospital administrative tasks by providing an efficient and user-friendly graphical interface to manage daily operations[cite: 3].

## Key Features
The system interface is organized into distinct tabs using `JTabbedPane`[cite: 3], offering the following functionalities:
*   **Patient Management**: Add new patients, update details, delete records, and view the complete patient list[cite: 3].
*   **Doctor Management**: Add and manage doctor details, including their specialization and availability[cite: 3].
*   **Appointment Management**: Book and cancel appointments by linking patients with doctors based on specific dates, times, and statuses[cite: 3].
*   **Report Generation**: Generate and view formatted reports for patients, doctors, and appointments directly in dialog boxes[cite: 3].

## Technologies & Architecture
*   **Programming Language**: Java[cite: 3]
*   **GUI Framework**: Java Swing & AWT (utilizing components like `JFrame`, `JTable`, `JComboBox`, etc.)[cite: 3]
*   **Data Structure**: Utilizes `ArrayList` to store objects (Patients, Doctors, Appointments) in memory[cite: 3]
*   **Architecture**: Follows a layered architecture separated into a Presentation Layer (GUI), Business Logic Layer, and Data Layer[cite: 3].

## Core OOP Concepts Applied
This project serves as a practical implementation of fundamental OOP concepts[cite: 3]:
*   **Encapsulation**: Secures data by keeping members private and accessing them strictly through getter and setter methods[cite: 3].
*   **Abstraction**: Hides internal processing logic behind simple user interface triggers like "Add Patient" buttons[cite: 3].
*   **Polymorphism**: Utilizes method overriding, such as overriding `isCellEditable` to control user interaction with table models[cite: 3].

## Limitations & Future Scope
Currently, the application acts as a single-user system that stores data temporarily in memory without a persistent database[cite: 3]. Future enhancements planned for this project include:
*   Database integration using MySQL or Oracle[cite: 3].
*   Adding a robust login authentication system[cite: 3].
*   Implementing email/SMS notifications and online appointment booking features[cite: 3].

## Getting Started

### Prerequisites
*   Java Development Kit (JDK) 8 or higher.
*   An IDE such as Eclipse, IntelliJ IDEA, or NetBeans[cite: 3].

### How to Run
1. Clone this repository to your local machine.
2. Open the project in your preferred Java IDE[cite: 3].
3. Locate the main application file (e.g., `HospitalManagementSystem.java`) and run the project.
