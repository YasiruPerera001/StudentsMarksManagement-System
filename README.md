# 🎓 Student Marks Management System (Java)

A **console-based Student Marks Management System** written in Java.  
This program allows teachers or administrators to input student marks, perform calculations (total, average, highest, lowest), search student details, and display results in a structured way.

---

## 🚀 Features
- ✍️ **Input Marks**
  - Add student names with subject marks (up to 10 subjects per student)
  - Duplicate name detection (prevents re-adding same student)
- 🧮 **Find Calculations**
  - Total marks
  - Average marks
  - Highest mark
  - Lowest mark
- 🔍 **Search Student Marks**
  - Find number of subjects a student has added
  - Search specific subject marks
- 🏆 **Best Student Marks**
  - Display student’s marks in descending order
- 📑 **Results Sheet**
  - Show grades per subject (`A+`, `A`, `B+`, `B`, `C+`, `C`, `S`, `F`)
  - Pass/Fail message based on average score
- 🧹 Clear console for better readability
- ❌ Exit system gracefully

---

## 🛠️ Technologies Used
- **Java SE (Standard Edition)**
- **OOP Concepts** (classes, arrays, encapsulation)
- **Console-based menu-driven design**
- **Sorting Algorithm** (Bubble sort for best marks)

---

## 📂 Project Structure

StudentManagementSystem/
│── StudentManagementSystem.java # Main application logic
│── README.md # Project documentation

---

## ▶️ How to Run
1. Clone the repository:
   ```bash
   git clone https://github.com/YasiruPerera001/StudentManagementSystem.git
   cd StudentManagementSystem
2. Compile the Java file:
  javac StudentManagementSystem.java

3. Run the program:
  java StudentManagementSystem

-------------------------------------------------------------------------------------------
|                                STUDENT MARKS MANAGEMENT SYSTEM                         |
-------------------------------------------------------------------------------------------

    [1] Input Marks
    [2] Find Total/Average/Highest/Lowest Marks
    [3] Search Student Marks
    [4] Best Student Marks
    [5] Display Results
    [6] Exit

Enter an option >

📖 Concepts Learned

Using multi-dimensional arrays (marks[][]) to store student marks

String comparison (equalsIgnoreCase) to prevent duplicate student names

Implementing bubble sort for ranking marks

Designing menu-driven console applications

Working with methods for modularity

💡 Future Improvements

Store data in a file or database (persistence)

Add subject names instead of only subject numbers

Display class-wide statistics (e.g., top student overall, subject averages)

Build a GUI version using JavaFX or Swing

👨‍💻 Author
[**Yasiru Perera**](https://github.com/YasiruPerera001)
