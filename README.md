# 🎫 Day 3 Project 2 – Menu-Driven Ticketing System

A console-based Java application that registers users and manages support tickets through an interactive menu. Built with Java 17 and Maven.

---

## 📁 Project Structure

```
src/main/java/com/day3proj2/
├── App.java
├── models/
│   ├── User.java
│   └── Ticket.java
├── services/
│   ├── UserService.java
│   └── TicketService.java
└── exceptions/
    ├── InvalidAgeException.java
    └── InvalidTitleException.java
```

---

## ⚙️ Features

- Register multiple users with age validation (must be 18+)
- Menu-driven ticket management: add and list tickets
- Custom exceptions for invalid age and blank ticket titles
- All errors logged to `error.log` with timestamps

---

## 🚀 How to Run

```bash
mvn compile exec:java -Dexec.mainClass="com.day3proj2.App"
```

---

## 🖥️ Sample Output

```
=== User Registration (type 'exit' to stop) ===
Enter username (or 'exit'): kaviya
Enter age: 20
Registered: User{username='kaviya', age=20}
Enter username (or 'exit'): exit

=== Ticketing System (logged in as: kaviya) ===

1. Add Ticket
2. List Tickets
3. Exit
Choose: 1
Enter ticket title: Fix login bug
Ticket added successfully.

1. Add Ticket
2. List Tickets
3. Exit
Choose: 3
Goodbye!
```

---

## 🛡️ Validation & Error Logging

| Scenario | Exception | Logged |
|---|---|---|
| Age below 18 | `InvalidAgeException` | ✅ Yes |
| Blank ticket title | `InvalidTitleException` | ✅ Yes |
| Non-numeric age input | `NumberFormatException` | ✅ Yes |

Example `error.log` entry:
```
[2025-07-10T14:32:10.123] ERROR: Age must be 18 or above. Got: 15
```

---

## 🛠️ Tech Stack

- Java 17
- Maven
- Scanner (user input)
- FileWriter (exception logging)
- LocalDateTime (timestamps)
