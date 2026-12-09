# 💰 Walletco — Student Allowance & Expense Tracker

A simple console-based Java application to help students track their personal allowance and daily expenses efficiently.

---

## 📌 Project Overview

**Walletco** is a student-friendly budget tracker that allows users to record expenses by category, view a detailed spending summary, and monitor their remaining balance. Built with simplicity in mind, it requires no database or internet connection — just Java installed on your computer.

---

## ✨ Features

- 👤 **Student Profile** — Enter your name and total allowance
- 📂 **Expense Categories** — Organize expenses into Food, Transportation, School Supplies, Personal Items, and Other
- ✅ **Input Validation** — Prevents blank entries, negative amounts, and invalid inputs
- 📊 **Detailed Summary** — Shows all recorded expenses, total spent, and remaining balance
- 🔁 **Multi-Session Support** — Track expenses for multiple students in one program run
- 💻 **Lightweight & Portable** — No installation required; runs in any terminal with Java

---

## 🛠️ How to Run

### Prerequisites

- Java Development Kit (JDK 17 or higher) installed on your system

### Step-by-Step Instructions

**1. Navigate to the project folder**

```
cd Walletco-main
```

**2. Compile the program**

```
javac -d bin src/ExpenseTracker.java
```

**3. Run the program**

```
java -cp bin ExpenseTracker
```

---

## 📖 How to Use

1. **Enter your name** when prompted
2. **Input your allowance amount** for the period
3. **Add expenses** one at a time:
   - Choose a category from the menu
   - Enter a short description
   - Enter the amount spent
4. Type **`no`** when finished adding expenses
5. **View your summary** — see all expenses listed, total spent, and what's remaining
6. Choose to **track another student** or exit the program

---

## 📂 Project Structure

```
Walletco/
├── .vscode/
├── src/
│   └── ExpenseTracker.java
├── bin/
└── README.md
```

---

## 🔧 Technologies Used

- **Programming Language:** Java
- **IDE:** Visual Studio Code
- **Libraries:** Standard Java only
- **Version Control:** GitHub

---

## 🚀 Future Enhancements

- Save expenses to a text file
- Date and time tracking
- Graphical User Interface
- Edit or delete entries
- Monthly spending reports
