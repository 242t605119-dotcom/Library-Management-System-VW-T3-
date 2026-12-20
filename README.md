# Library Management System

## Project Overview
The Library Management System is a Java-based application designed to manage library operations efficiently. It allows users to add books, register members, search for books, issue and return books, and track overdue books.

The project uses Java Collections, LocalDate, Comparator, and File Handling to organize library records and maintain data even after the application is closed.

## Features
- Add and manage books.
- Register library members.
- Search books by title or author.
- Issue books to members.
- Return borrowed books.
- Calculate 14-day loan periods.
- Display overdue books.
- Sort books alphabetically by title.
- Sort borrowed books by due date.
- Save and load library records using CSV files.

## Technologies Used
- Java
- HashMap
- ArrayList
- Comparator
- LocalDate
- File Handling
- CSV

## Project Structure
```text
LibraryManagementSystem/
│
├── src/
│   ├── Book.java
│   ├── Member.java
│   ├── Library.java
│   ├── FileManager.java
│   └── Main.java
│
├── data/
│   ├── books.csv
│   ├── members.csv
│   └── loans.csv
│
└── README.md
```

## How to Run

### 1. Compile the project
```bash
javac -d out src/*.java
```

### 2. Run the application
```bash
java -cp out Main
```

## Sample Operations
1. Add a new book.
2. Register a member.
3. Search for a book using its title or author.
4. Issue a book to a member.
5. Return a borrowed book.
6. View overdue books.
7. Display books sorted by title.
8. Display borrowed books sorted by due date.

## Data Storage
The application stores book, member, and loan information in CSV files. Existing records are loaded when the application starts, helping preserve data between sessions.

## Learning Outcomes
- Practical use of Java Collections Framework.
- Understanding object-oriented programming.
- Working with dates using LocalDate.
- Implementing sorting using Comparator.
- Reading and writing files in Java.

## Author
T. Nandhini
