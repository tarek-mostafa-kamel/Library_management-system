# 📚 Library Management System

<p align="center">
  A Java-based Library Management System designed to simplify and organize everyday library operations.
</p>

<p align="center">
  ☕ Java | 🧩 OOP | 🏗️ SOLID Principles | 🎯 Design Patterns
</p>

---

## 📖 About the Project

The **Library Management System** is a Java application that simulates the daily operations of a library.

The main purpose of this project is to organize how books and members are managed, making it easier to track available books, borrowed books, borrowing records, and late returns.

## 👥 User Roles

### 👤 1. Member
- View available books.
- Borrow books.
- Return borrowed books.
- Check borrowing information.

### 🧑‍💼 2. Librarian
- Manage book-related operations.
- Handle borrowing and returning processes.
- Assist with library records.

### 🛡️ 3. Admin
- Manage system operations.
- Handle user-related administration.

## 📚 Book Management

Each book is represented as an object containing:
- Book ID
- Title
- Author
- Availability Status

## 🔄 Borrowing & Returning Process

The system uses a `BorrowRecord` object to represent each borrowing operation.

A borrowing record connects the borrowed book, member, due date, and actual return date.

## 💰 Overdue & Late Fee Calculation

The system uses:
- `OverdueCalculator` to determine overdue days.
- `LateFeeCalculator` to calculate late fees.

## 🧩 Object-Oriented Programming

- **Encapsulation:** Protecting object data.
- **Inheritance:** Sharing properties and behavior.
- **Polymorphism:** Using different user types through a common parent.
- **Abstraction:** Defining common behavior through abstract classes and interfaces.

## 🏗️ SOLID Principles

| Principle | Description |
|---|---|
| Single Responsibility | Each class has a specific responsibility. |
| Open/Closed | Classes can be extended without unnecessary modification. |
| Liskov Substitution | Subclasses can replace their parent types. |
| Interface Segregation | Interfaces focus on specific responsibilities. |
| Dependency Inversion | Depend on abstractions rather than concrete implementations. |

## 🎯 Design Patterns

| Pattern | Purpose |
|---|---|
| Singleton | Provides a shared instance. |
| Factory Method | Creates different types of objects. |
| Proxy | Controls access to objects. |
| Adapter | Makes incompatible interfaces work together. |
| Decorator | Adds responsibilities dynamically. |

## 🛠️ How to Run in Apache NetBeans

### Prerequisites
- JDK 17 or later.
- Apache NetBeans.
 
### Steps

1. Open Apache NetBeans.
2. Go to **File → Open Project**.
3. Select the project folder.
4. Press **F6** or click **Run Project**.

The SQLite JDBC driver is included in the `lib` directory.

## 🎬 Example Scenario

Imagine Ahmed wants to borrow a book:

1. Ahmed enters the system as a Member.
2. He selects an available book.
3. The system creates a borrowing record.
4. The book's status changes to borrowed.
5. Ahmed returns the book.
6. The system checks the return date.
7. If the book is late, the system calculates the late fee.

## 🚀 Future Improvements

- 🗄️ Database integration and improvements.
- 🖥️ Graphical User Interface (GUI).
- 🔐 Authentication and authorization.
- 🔎 Advanced book search and filtering.
- ☁️ Deployment using Docker and AWS.