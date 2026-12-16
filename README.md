# 📚 Library Management System


## 📖 About the Project

The **Library Management System** is a Java application that simulates the daily operations of a library.

The main purpose of this project is to organize how books and members are managed, making it easier to track available books, borrowed books, borrowing records, and late returns.

Instead of handling library operations manually, the system provides a structured approach to managing these activities through different user roles.

## 👥 User Roles

The system is designed around three main types of users:

### 👤 1. Member

A Member represents someone who uses the library.

- 📚 View available books.
- 📥 Borrow books.
- 📤 Return borrowed books.
- 🧾 Check borrowing information.

### 🧑‍💼 2. Librarian

A Librarian is responsible for handling the library's daily operations.

- 📖 Manage book-related operations.
- 🔄 Handle borrowing and returning processes.
- 📋 Assist with library records.

### 🛡️ 3. Admin

The Admin is responsible for administrative tasks within the system.

- ⚙️ Manage system operations.
- 👥 Handle user-related administration.

## 📚 Book Management

Each book is represented as an object containing information such as:

- 🆔 Book ID
- 📝 Title
- ✍️ Author
- 📌 Availability Status

The system checks the availability of a book before allowing a borrowing operation.

**Example:**

1. A member selects a book.
2. The system checks whether it is available.
3. If available, the borrowing process proceeds.
4. The book's status changes to borrowed.

## 🔄 Borrowing & Returning Process

The system uses a `BorrowRecord` object to represent each borrowing operation.

A borrowing record connects:

- 📚 The borrowed book.
- 👤 The member who borrowed it.
- 📅 The due date.
- 📆 The actual return date.

This allows the system to track each borrowing operation independently.

## 💰 Overdue & Late Fee Calculation

The system handles late book returns through two separate responsibilities.

### 📅 Overdue Calculation

The `OverdueCalculator` determines how many days a book is overdue.

If the book is returned on or before the due date, the overdue days are zero.

### 💵 Late Fee Calculation

The `LateFeeCalculator` calculates the fee based on the number of overdue days.

**Example:**

| Information        |      Value |
| ------------------ | ---------: |
| Due Day            |         10 |
| Return Day         |         14 |
| Overdue Days       |          4 |
| Fee Per Day        |      5 EGP |
| **Total Late Fee** | **20 EGP** |

## 🧩 Object-Oriented Programming

The project demonstrates the main OOP concepts:

- 🔒 **Encapsulation:** Protecting and organizing object data.
- 🧬 **Inheritance:** Sharing common properties and behavior between user classes.
- 🎭 **Polymorphism:** Using different user types through a common parent type.
- 🧱 **Abstraction:** Defining common behavior through abstract classes and interfaces.

## 🏗️ SOLID Principles

The project applies the five SOLID principles:

| Principle                     | Description                                                  |
| ----------------------------- | ------------------------------------------------------------ |
| **S** – Single Responsibility | Each class has a specific responsibility.                    |
| **O** – Open/Closed           | Classes can be extended without unnecessary modification.    |
| **L** – Liskov Substitution   | Subclasses can replace their parent types.                   |
| **I** – Interface Segregation | Interfaces should focus on specific responsibilities.        |
| **D** – Dependency Inversion  | Depend on abstractions rather than concrete implementations. |

## 🎯 Design Patterns

The project demonstrates five design patterns:

| Pattern           | Purpose                                                 |
| ----------------- | ------------------------------------------------------- |
| 🔹 Singleton      | Provides a shared instance for library data management. |
| 🔹 Factory Method | Creates different types of library users.               |
| 🔹 Proxy          | Controls access to objects and operations.              |
| 🔹 Adapter        | Makes incompatible interfaces work together.            |
| 🔹 Decorator      | Adds responsibilities to objects dynamically.           |

## 🎬 Example Scenario

Imagine Ahmed wants to borrow a book:

1. 👤 Ahmed enters the system as a Member.
2. 📚 He selects an available book.
3. 🧾 The system creates a borrowing record.
4. 🔄 The book's status changes to borrowed.
5. 📤 Ahmed returns the book.
6. 📅 The system checks the return date.
7. 💰 If the book is late, the system calculates the late fee.

This scenario demonstrates the main workflow of the application.

## 🛠️ How to Run in Apache NetBeans

### Prerequisites

- **JDK** (e.g., JDK 17, 21, or 25 — install the JDK before NetBeans).
- **Apache NetBeans** (use NetBeans 27 or later if running on JDK 25).

### Steps

1. **Open / Import the Project:**
   - Open **Apache NetBeans** and go to **File → New Project...**.
   - Select **Java with Ant → Java Project with Existing Sources**, then click **Next**.
   - Set **Project Name** (e.g., `Library_management-system`) and **Project Folder**, then click **Next**.
   - Under **Source Package Folders**, click **Add Folder...**, select this repository folder (`Library_management-system`), and click **Finish**.

2. **Add the SQLite JDBC Driver:**
   - Right-click the project in the **Projects** panel → **Properties**.
   - Go to **Libraries** → **Classpath** → click **`+` (Add JAR/Folder)**.
   - Select `lib/sqlite-jdbc-3.55.0.0.jar`.

3. **Configure Run Settings:**
   - In **Project Properties**, go to **Run**.
   - Set **Main Class** to `Main`.
   - Set **Working Directory** to the `Library_management-system` repository folder so SQLite reads/writes `library.db` in the project directory.
   - *(Optional on JDK 25)* Set **VM Options** to `--enable-native-access=ALL-UNNAMED` to hide the SQLite native-access warning.
   - Click **OK**.

4. **Run the Project:**
   - Press **F6** (or click the green **Run Project** ▶ button).
   - NetBeans will automatically create `library.db` on the first run and display the output in the **Output** window.

## 🚀 Future Improvements

- 🗄️ Database integration for persistent data storage.
- 🖥️ Graphical User Interface (GUI).
- 🔐 Authentication and authorization.
- 🔎 Advanced book search and filtering.
- ☁️ Deployment using Docker and AWS.

