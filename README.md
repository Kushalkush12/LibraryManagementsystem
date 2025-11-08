# Library Management System

A Java-based Library Management System that provides a comprehensive solution for managing books, members, and library transactions.

## 📋 Features

- **Book Management**: Add, remove, and search for books in the library inventory
- **Member Management**: Register and manage library members
- **Transaction Tracking**: Record and monitor book borrowing and return transactions
- **Librarian Operations**: Administrative functions for library staff
- **Data Persistence**: Store library data in text files for persistence across sessions
- **User-Friendly Interface**: Interactive console-based menu system

## 🏗️ Project Structure

```
LibraryManagementsystem/
├── src/
│   ├── Book.java              # Book entity class
│   ├── Member.java            # Member entity class
│   ├── User.java              # User base class
│   ├── Librarian.java         # Librarian class
│   ├── Library.java           # Core library management logic
│   ├── LibraryOperations.java # Interface for library operations
│   ├── LibraryApp.java        # Main application entry point
│   └── Transaction.java       # Transaction record class
├── data/
│   └── books.txt              # Persistent book data storage
├── .gitignore
└── LibraryManagementSystem.iml
```

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- Any Java IDE (IntelliJ IDEA, Eclipse, NetBeans) or a text editor with Java support

### Installation

1. Clone the repository:
```bash
git clone https://github.com/Kushalkush12/LibraryManagementsystem.git
```

2. Navigate to the project directory:
```bash
cd LibraryManagementsystem
```

3. Compile the Java files:
```bash
javac src/*.java
```

4. Run the application:
```bash
java -cp src LibraryApp
```

## 💻 Usage

Once the application is running, you can:

1. **Add Books**: Register new books with title, author, and ISBN details
2. **Search Books**: Find books by title, author, or ISBN
3. **Register Members**: Add new library members to the system
4. **Borrow Books**: Record book checkouts for members
5. **Return Books**: Process book returns and update availability
6. **View Transactions**: Track the history of library operations

## 🗂️ Classes Overview

- **Book**: Represents a book with properties like title, author, ISBN, and availability status
- **Member**: Represents a library member who can borrow books
- **User**: Base class for different types of library users
- **Librarian**: Extends User class with administrative privileges
- **Library**: Core class containing library management logic and operations
- **LibraryOperations**: Interface defining standard library operations
- **Transaction**: Records details of book borrowing and returning
- **LibraryApp**: Main class with the application entry point and user interface

## 📝 Data Storage

The system uses file-based storage in the `data/` directory:
- `books.txt`: Stores book information

## 🤝 Contributing

Contributions are welcome! Feel free to:
1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is available for educational and personal use.

## 👤 Author

**Kushalkush12**
- GitHub: [@Kushalkush12](https://github.com/Kushalkush12)

## 🔗 Repository

[https://github.com/Kushalkush12/LibraryManagementsystem](https://github.com/Kushalkush12/LibraryManagementsystem)

---

Made with ☕ and Java
```
