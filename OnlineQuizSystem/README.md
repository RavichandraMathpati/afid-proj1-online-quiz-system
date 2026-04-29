# Online Quiz System (Java + JDBC + MySQL)

A simple, beginner-friendly **console-based Online Quiz System** built in Java
using **JDBC** and **MySQL**. The project follows the **DAO design pattern** and
keeps everything in a single package for easy reading.

---

## Features

### Admin
1. Add Question
2. View All Questions
3. Delete Question

### User
1. Register
2. Login
3. Take Quiz (questions shown one by one, A/B/C/D input)
4. View past scores

All SQL queries use **`PreparedStatement`** (safe from SQL injection),
exceptions are handled, and every feature lives in its own method.

---

## Project Structure

```
OnlineQuizSystem/
├── src/
│   └── quizsystem/
│       ├── User.java          # Model: user
│       ├── Question.java      # Model: quiz question
│       ├── DBConnection.java  # JDBC connection helper
│       ├── QuizDAO.java       # All database operations (DAO)
│       └── Main.java          # Menu-driven console UI
├── sql/
│   └── schema.sql             # MySQL schema + sample questions
├── lib/                       # Place mysql-connector-j-x.x.x.jar here
└── README.md
```

---

## Prerequisites

- **JDK 8 or higher** (`java -version`)
- **MySQL Server** running locally
- **MySQL JDBC Driver** (Connector/J) — download
  `mysql-connector-j-x.x.x.jar` from
  <https://dev.mysql.com/downloads/connector/j/> and place it in the `lib/` folder.

---

## Database Setup

Run the schema script in MySQL:

```bash
mysql -u root -p < sql/schema.sql
```

This creates the database `quiz_db`, the three tables (`users`, `questions`,
`scores`), and inserts 5 sample questions so you can try the quiz right away.

### SQL Reference (also in `sql/schema.sql`)

```sql
CREATE DATABASE IF NOT EXISTS quiz_db;
USE quiz_db;

CREATE TABLE users (
    id        INT AUTO_INCREMENT PRIMARY KEY,
    username  VARCHAR(100) NOT NULL UNIQUE,
    password  VARCHAR(100) NOT NULL
);

CREATE TABLE questions (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    question       TEXT          NOT NULL,
    optionA        VARCHAR(100)  NOT NULL,
    optionB        VARCHAR(100)  NOT NULL,
    optionC        VARCHAR(100)  NOT NULL,
    optionD        VARCHAR(100)  NOT NULL,
    correctAnswer  CHAR(1)       NOT NULL
);

CREATE TABLE scores (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    user_id  INT NOT NULL,
    score    INT NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);
```

---

## Configure the Connection

Edit `src/quizsystem/DBConnection.java` and update credentials if needed:

```java
private static final String URL =
        "jdbc:mysql://localhost:3306/quiz_db?useSSL=false&serverTimezone=UTC";
private static final String USER = "root";
private static final String PASSWORD = "root";
```

---

## Build and Run

From the project root:

### 1. Compile

```bash
javac -d out -cp "lib/*" src/quizsystem/*.java
```

### 2. Run

**Linux / macOS:**

```bash
java -cp "out:lib/*" quizsystem.Main
```

**Windows:**

```cmd
java -cp "out;lib/*" quizsystem.Main
```

---

## Sample Console Output

```
============================================
        ONLINE QUIZ SYSTEM (JDBC)
============================================

--------------- MAIN MENU ---------------
1. Admin
2. User
3. Exit
-----------------------------------------
Enter your choice: 2

--------------- USER MENU ---------------
1. Register
2. Login
3. Back to Main Menu
-----------------------------------------
Enter your choice: 1

--- Register New User ---
Choose a username: alice
Choose a password: secret
Registration successful! Your user ID is 1

--------------- USER MENU ---------------
1. Register
2. Login
3. Back to Main Menu
-----------------------------------------
Enter your choice: 2

--- Login ---
Username: alice
Password: secret
Welcome, alice!

--------------- USER MENU ---------------
Logged in as: alice
1. Take Quiz
2. View My Scores
3. Logout
4. Back to Main Menu
-----------------------------------------
Enter your choice: 1

--- Quiz Time! ---

Q1. Which language runs on the JVM?
   A) Python
   B) Java
   C) Ruby
   D) C++
Your answer (A/B/C/D): b
Correct!

Q2. Which keyword is used to inherit a class in Java?
   A) extends
   B) implements
   C) inherits
   D) super
Your answer (A/B/C/D): a
Correct!

Q3. Which JDBC interface is used to execute parameterized SQL?
   A) Statement
   B) Connection
   C) PreparedStatement
   D) ResultSet
Your answer (A/B/C/D): c
Correct!

Q4. Default port for MySQL is?
   A) 3306
   B) 5432
   C) 1521
   D) 8080
Your answer (A/B/C/D): a
Correct!

Q5. Which method is used to get a Connection from DriverManager?
   A) getConnect()
   B) connect()
   C) getConnection()
   D) newConnection()
Your answer (A/B/C/D): c
Correct!

=========================================
Quiz finished!
Your score: 5 / 5
=========================================
Score saved.
```

---

## Steps to Run (Quick Reference)

1. Install **JDK** and **MySQL**.
2. Download the **MySQL Connector/J** JAR and place it in `lib/`.
3. Run `mysql -u root -p < sql/schema.sql` to create the database.
4. Update credentials in `src/quizsystem/DBConnection.java` if needed.
5. Compile: `javac -d out -cp "lib/*" src/quizsystem/*.java`
6. Run: `java -cp "out:lib/*" quizsystem.Main`  *(use `;` instead of `:` on Windows)*
7. Use the **Admin** menu to add questions, then the **User** menu to register,
   login, take the quiz, and view scores.

---

## Design Notes

- **Models** (`User`, `Question`) are plain Java classes with getters/setters.
- **`DBConnection`** is a tiny helper that returns a singleton JDBC `Connection`.
- **`QuizDAO`** isolates all SQL — every method uses `PreparedStatement`, and
  resources are auto-closed with `try-with-resources`.
- **`Main`** only handles console input/output and calls into the DAO.

This separation keeps the code clean, easy to read, and easy to extend
(e.g., a Swing UI or REST API could plug into the same DAO without changes).
