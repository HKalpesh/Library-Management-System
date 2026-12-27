# Library Management System

## About the Project

The Library Management System is a console-based Java application that I developed from scratch to practise Core Java and object-oriented programming.

The application allows users to manage a basic collection of books. Users can add books, view the available books, search for a particular book, issue books, and return previously issued books.

I also implemented custom exception handling to manage situations such as searching for a book that doesn't exist, issuing an unavailable book, or trying to issue a book that has already been issued.

The project includes a simple fine calculation system for books returned after the allowed borrowing period.

## Features

### User Details
- Accept user details such as name, department, and roll number.
- Store user information using a separate User class.
- Use getter methods to access user details.

### Book Management
- Add new books to the library.
- Display all currently available books.
- Search for a book by its name.
- Issue an available book.
- Return an issued book.

### Issue and Return Management
- Maintain a list of available books.
- Track issued books along with their borrowing dates.
- Prevent issuing a book that is already issued.
- Calculate the number of days a book has been borrowed.
- Calculate overdue fines when a book is returned after 7 days.

### Fine Calculation
- The allowed borrowing period is 7 days.
- A fine of 10 per additional day is calculated for overdue returns.

For example, if a book is borrowed for 10 days:

`Fine = (10 - 7) × 10 = 30`

## Technology Used

- **Language:** Java
- **Concepts:** Object-Oriented Programming, Encapsulation, Collections Framework, Exception Handling
- **Collections:** ArrayList and HashMap
- **Exception Handling:** Custom Exceptions
- **IDE:** IntelliJ IDEA

## Project Structure

```text
Library_management_system/
│
├── Main.java
├── Library.java
└── User.java
```

### File Description

**1. Main.java**
- Contains the main method and application entry point.
- Accepts user details through the console.
- Displays a menu for library operations.
- Handles user input using the Scanner class.
- Calls the appropriate methods based on the selected operation.
- Handles custom exceptions during book searching and issuing.

**2. Library.java**
- Maintains the available books using an ArrayList.
- Maintains issued books and their borrowing dates using a HashMap.
- Implements add, view, search, issue, and return operations.
- Calculates fines for overdue books.
- Defines custom exceptions for book-related errors.

**3. User.java**
- Stores user information such as name, department, and roll number.
- Uses private final fields to maintain encapsulation.
- Provides getter methods to access user information.
- Includes a method to display user details.

## Custom Exceptions

The project uses three custom exceptions:

| Exception | Purpose |
|---|---|
| `BookNotFound` | Thrown when a searched book is unavailable. |
| `IssuedBookNotFound` | Thrown when a requested book cannot be issued. |
| `AlreadyIssuedException` | Thrown when someone tries to issue a book that is already issued. |

These exceptions help handle specific situations instead of relying only on generic error handling.

## How It Works

1. The application starts by accepting the user's name, department, and roll number.
2. A Library object is created to manage the book collection.
3. A menu is displayed with options for adding, viewing, searching, issuing, and returning books.
4. When a book is issued, it is removed from the available book list and stored in the issued book collection along with its borrowing date.
5. When a book is returned, the application calculates the borrowing period.
6. If the borrowing period exceeds 7 days, a fine is calculated at 10 per additional day.
7. The returned book is added back to the available book list.

## How to Run

1. Clone the repository:

```bash
git clone https://github.com/HKalpesh/Library-Management-System.git
```

2. Open the project in IntelliJ IDEA or another Java IDE.

3. Make sure Java is installed and configured.

4. Compile the Java files:

```bash
javac Main.java Library.java User.java
```

5. Run the application:

```bash
java Main
```

## Java Concepts Practiced

While developing this project independently, I gained practical experience with:

- Classes and objects.
- Encapsulation using private fields and getter methods.
- Constructors.
- ArrayList for managing available books.
- HashMap for tracking issued books.
- Custom exception creation.
- Exception handling using try-catch.
- Switch expressions and menu-driven programming.
- Basic application logic and collection management.

## Future Improvements

- Add a database using MySQL to store books and user records permanently.
- Maintain multiple copies of the same book.
- Track which user has issued each book.
- Add book IDs instead of relying only on book names.
- Implement a proper date-based borrowing and return system.
- Maintain a complete issue and return history.
- Add a graphical interface or web-based application.

---

**Project Status:** Basic implementation completed.

**Developed independently as a hands-on project to strengthen my understanding of Core Java, OOP, Collections Framework, and Exception Handling.
