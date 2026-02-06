# slayersaqib-repo-411f9bea-1245-45e4-9e97-7d8483d5aa93

---

# Assignment 1 — Bank Account Management System

---

A Java-based Bank Account Management System that supports Checking and Savings accounts, handles deposits, withdrawals, transfers, and monthly processing such as interest calculation.

The project follows clean object-oriented design, core SOLID principles, and includes comprehensive positive and negative test coverage using JUnit 5.

---

## Features
- Open and close bank accounts

- Support for Checking and Savings account types

- Deposit and withdraw funds

- Transfer money between accounts

- Track transaction history per account

- Apply monthly interest

- Handle invalid inputs and edge cases safely

- Fully unit-tested using JUnit 5

---

## Technology Stack

- Java 8+
- Maven
- JUnit 5
- IntelliJ IDEA

---

## Build the project

To run this Project Assignment1, plz run these command from the root directory one by one

```bash
cd Assignment1
java -version
mvn -version
mvn clean package
java -cp target/classes org.example.BankMainDemo 

```

---
## Sample Input
Sample input present in BankMainDemo

BankApplication bank = new BankApplication()

Account acc1 = bank.openAccount("Aman", AccountType.CHECKING, 1000)

Account acc2 = bank.openAccount("Rohit", AccountType.SAVINGS, 500)

bank.deposit(acc1.getAccNo(), 200)

bank.withdraw(acc1.getAccNo(), 300)

bank.transfer(acc1.getAccNo(), acc2.getAccNo(), 200)


## Sample Output

Deposit SUCCESS — Balance: 1200

Withdrawal SUCCESS — Balance: 900

Transfer SUCCESS

From Account Balance: 700

To Account Balance: 700

---

## Assumptions & Design Decisions

- Account numbers are auto-generated

- Application is in-memory only (no database)

- Checking accounts have no minimum balance

- Savings accounts earn monthly interest

- Transfers require successful withdrawal before deposit

- Invalid inputs return failed transactions gracefully

# Assingment 2 -- Student GradeBook System

A Java-based **Student GradeBook System** that tracks assignments across weighted grading categories, calculates final course grades, GPA, and generates formatted transcripts.

The project follows **SOLID principles**, clean object-oriented design, and includes comprehensive **positive and negative test coverage** using JUnit 5.

---

##  Features

- Add and manage students
- Enroll students in multiple courses
- Track assignments across grading categories
- Calculate category averages, final percentages, letter grades
- Calculate GPA (credit-hour weighted)
- Generate formatted transcripts
- Handle edge cases safely
- unit-tested

---

##  Grading Rules

| Category     | Weight |
|--------------|--------|
| HOMEWORK     | 20%    |
| QUIZZES      | 20%    |
| MIDTERM      | 25%    |
| FINAL_EXAM   | 35%    |
| **Total**    | **100%** |

### Letter Grade Mapping

| Percentage | Letter | GPA |
|------------|--------|-----|
| 90 – 100   | A      | 4.0 |
| 80 – 89    | B      | 3.0 |
| 70 – 79    | C      | 2.0 |
| 60 – 69    | D      | 1.0 |
| < 60       | F      | 0.0 |

---

##  Technology Stack

- Java 8+
- Maven
- JUnit 5
- IntelliJ IDEA 

---

## Build the project

To run this Project Assignment2, plz run these command from the root directory one by one

Verify:
```bash
cd Assignment2
java -version
mvn -version
mvn clean package
java -cp target/classes org.example.GradeBookDemo
```
---
## Assumption 
1. Grading categories and weights are fixed

2. Course grade is valid only if all categories are present

3. GPA uses credit weighting

4. Student IDs and course names are unique

5. Console output only (no database or UI)

---


## Sample Input 
Present in GradeBookDeo.java class 

Course math = new Course("Math", 4)

math.addAssignment(new Assignment("HW1", 18, 20, GradeCategory.HOMEWORK))

math.addAssignment(new Assignment("Quiz1", 15, 20, GradeCategory.QUIZZES))

math.addAssignment(new Assignment("Midterm", 70, 100, GradeCategory.MIDTERM))

math.addAssignment(new Assignment("Final", 80, 100, GradeCategory.FINAL_EXAM))

gradeBook.enrollInCourse("S1", math)

## Sample Output 

---------------------------

After running the GradeBookDemo file Output looks like this

Transcript for Aman (S1)

Math | 76.00% | C
Physics | 72.50% | C

Cumulative GPA: 2.00
---------------------------
Transcript for Sumit (S2)

Chemistry | 0.00% | F
Biology | 65.00% | D

Cumulative GPA: 0.80
---------------------------
Transcript for Puneeth (S3)

History | 0.00% | F

Geography | 0.00% | F

Economics | 0.00% | F

Cumulative GPA: 0.00






