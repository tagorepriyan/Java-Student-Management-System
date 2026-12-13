# Student Management System (Java)

A console-based Student Management System built with Core Java. It supports adding, viewing, searching, updating, and deleting student records. Records are saved locally in a CSV file so they remain available after restarting the program.

## Features
- Add a student with ID, name, course, and email
- View all student records
- Search for a student by ID
- Update student details
- Delete a student record
- Persistent storage using `students.csv`
- Input validation and duplicate-ID protection

## Concepts demonstrated
- Object-Oriented Programming (classes, objects, encapsulation)
- Collections (`ArrayList`)
- Exception handling
- File handling (`BufferedReader`, `BufferedWriter`)
- Methods and control flow

## Requirements
- JDK 8 or later

## Run
Open a terminal in this project directory and run:

```bash
javac -d out src/*.java
java -cp out Main
```

On Windows PowerShell, the same commands work if the JDK is added to `PATH`.

The application creates `students.csv` in the project directory the first time records are saved.

## Project structure
```text
Java-Student-Management-System/
├── README.md
├── .gitignore
└── src/
    ├── Main.java
    ├── Student.java
    └── StudentManager.java
```

## Example
Choose `1` to add a student, enter the requested details, then choose `2` to view saved records.
