# In-Memory Database (Command-Driven, TTL-Enabled)

## 📋 Overview
A thread-safe, in-memory key-value database that supports:
- **PUT, GET, DELETE** operations
- **TTL (Time-To-Live)** for automatic expiration
- **Command-based input**
- **Synchronized operations** for thread safety
- **Exception handling** for invalid inputs
- **Database lifecycle control** (START/STOP)

---

## 🏗️ Project Structure
```
src/main/java/com/database/
├── Main.java                      # Entry point
├── Command.java                   # Command model
├── CommandType.java               # Enum for command types
├── CommandParser.java             # Parses user input into commands
├── Database.java                  # Core database logic (thread-safe)
├── Entry.java                     # Data entry with TTL support
└── exceptions/
    ├── InvalidCommandException.java
    ├── KeyNotFoundException.java
    └── InvalidTTLException.java
```

---

## 🚀 Commands

### **PUT** - Store data
```
PUT <key> <value>
PUT <key> <value> <ttlMillis>
```
**Examples:**
```
PUT 1 hello
PUT 2 world 5000
```

### **GET** - Retrieve data
```
GET <key>
```
**Example:**
```
GET 1
```

### **DELETE** - Remove data
```
DELETE <key>
```
**Example:**
```
DELETE 1
```

### **STOP/START** - Pause/Resume database
```
STOP
START
```

### **EXIT** - Quit program
```
EXIT
```

---

## 🎯 How to Run

### **Using IntelliJ IDEA:**
1. Open project in IntelliJ
2. Navigate to `Main.java`
3. Right-click → Run 'Main.main()'

### **Using Maven:**
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.database.Main"
```

### **Using command line:**
```bash
cd target/classes
java com.database.Main
```

---

## 📺 Sample Session

```
=== In-Memory Database ===
Commands: PUT, GET, DELETE, STOP, START, EXIT

> PUT 1 hello
✅ PUT: Key 1 stored

> PUT 2 test 5000
✅ PUT: Key 2 stored

> GET 1
📦 Value: hello

> GET 2
📦 Value: test

> DELETE 1
🗑️  DELETE: Key 1 removed

> GET 1
🔍 Key not found: 1

> STOP
⏸️  Database STOPPED

> START
▶️  Database STARTED

> EXIT
👋 Exiting...
```

---

## 🧠 Design Decisions

### **OOP Principles**
- ✅ **Encapsulation**: Each class has clear responsibilities
- ✅ **Single Responsibility**: Parser, Database, Entry are separate
- ✅ **Exception Handling**: Custom exceptions for different error scenarios
- ✅ **Generics**: `Database<T>` and `Entry<T>` support any data type

### **Thread Safety**
- Used `synchronized` keyword on all database methods
- Ensures atomic PUT, GET, DELETE operations
- Prevents race conditions in multi-threaded scenarios

### **TTL Implementation**
- Stores expiry time as epoch milliseconds
- **Lazy expiration**: Removes entries on GET if expired
- `-1` means no expiry (permanent entry)

### **Command Parsing**
- Validates command syntax before execution
- Throws meaningful exceptions for invalid inputs
- Separates parsing logic from execution logic

---

## 🎓 Concepts Demonstrated

### **Phase 1-4 Implementation:**
- ✅ Command parser with input validation
- ✅ In-memory HashMap-based storage
- ✅ TTL support with expiry checking
- ✅ Lazy expiration on GET operations

### **OOP Concepts:**
- Encapsulation
- Exception handling
- Generics
- Enums

### **Concurrency:**
- Synchronized methods
- Thread-safe operations

---

## ⚠️ Current Limitations
- Single-threaded execution (no background cleanup thread yet)
- No data persistence (in-memory only)
- Basic string value support (can be extended to generic types)

---

## 🔮 Future Enhancements
- Add multithreading with command executor threads
- Implement background TTL cleanup thread
- Upgrade to `ConcurrentHashMap` for better scalability
- Add `volatile` for database lifecycle control
- Support `STOP` preventing writes (Phase 7)
- Performance testing with concurrent operations

---

## 👨‍💻 Author
**Jeevan Yadav**  
PEP Program Assignment - Phase 1-4  
Date: February 2026

---

## 📜 License
Educational project for placement preparation.

---

## 🙏 Acknowledgments
Built as part of PEP Student Evaluation Program.