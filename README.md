# Employee Management System

A menu-driven, console-based Employee Management System built with Core Java and Java 8+ features (Stream API, Lambda Expressions, Method References, Comparator).

Built as **Task 1** of the Java Technical Coding Assignment (Core Java and Advanced Java).

---

## Features

| Menu Option | Description |
|---|---|
| Add Employee | Add an employee with name, department, salary and experience |
| Search Employee | Opens the employee search sub-menu (below) |
| Delete Employee | Delete an employee by Employee ID |
| Exit | Close the application |

### Search sub-menu

1. Display all employees
2. Find employee by Employee ID
3. Find the employee with the highest salary
4. Sort employees by salary in descending order
5. Display employees whose salary is greater than 50,000

Invalid menu choices are handled with a custom `InvalidChoiceException`.

---

## Concepts Used

- **OOP:** Encapsulation (private fields with getters and setters), interfaces and their implementations
- **Collections:** `ArrayList`, `List`, `ListIterator`
- **Java 8+ Stream API:** `filter`, `reduce`, `sorted`, `forEach`, `toList`
- **Lambda expressions and method references:** `System.out::println`, `Employee::getEmployee_salary`
- **Comparator:** `Comparator.comparingDouble(...).reversed()`
- **Exception handling:** custom `InvalidChoiceException` with `try` / `catch`

---

## Project Structure

```
Employee_Management_System
└── src
    ├── module-info.java
    └── com/ems
        ├── EMSManuDriver.java             # main class (menu)
        ├── entity
        │   └── Employee.java              # Employee model
        ├── exception
        │   └── InvalidChoiceException.java
        ├── interfaces
        │   ├── IEmployeeCreation.java
        │   ├── IEmployeeDeletion.java
        │   └── IEmployeeRetrive.java
        └── oprations
            ├── EmployeeCreation.java
            ├── EmployeeDeletion.java
            └── EmployeeRetrive.java
```

### Employee fields

| Field | Type |
|---|---|
| employee_id | int |
| employee_name | String |
| employee_department | String |
| employee_salary | double |
| employee_experience | int (years) |

---

## Requirements

- JDK 17 or higher (the project is configured for a recent JDK in Eclipse)
- Eclipse IDE, or any terminal with `javac` and `java`

---

## How to Run

### Option 1: Eclipse

1. Open **File → Import → Existing Projects into Workspace**.
2. Select the `Employee_Management_System` folder and click **Finish**.
3. Open `src/com/ems/EMSManuDriver.java`.
4. Right-click and choose **Run As → Java Application**.
5. Enter your choices in the **Console** tab.

### Option 2: Command line

From the project root folder:

**Windows (PowerShell)**

```powershell
mkdir bin
javac -d bin (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp bin com.ems.EMSManuDriver
```

**Linux / macOS**

```bash
mkdir -p bin
javac -d bin $(find src -name "*.java")
java -cp bin com.ems.EMSManuDriver
```

---

## Notes

- Data is stored in memory (an `ArrayList`), so it is lost when the program exits.
- Names and departments are read with `Scanner.next()`, so enter them as a single word (for example `Aarav` or `HR`).

---

## Screenshots

### Main menu and add employee
![Main menu and add employee](screenshots/mainManu.png)

### Display all employees
![Display all employees](screenshots/displayAllEmployes.png)

### Employee with the highest salary
![Highest salary](screenshots/highestSalary.png)

### Employees sorted by salary (descending)
![Sorted by salary](screenshots/sortedBySalary.png)

### Employees with salary greater than 50,000
![Salary greater than 50,000](screenshots/SalaryMoreThan50000.png)

---

## Author

**Rahul Sathvara**
BCA (Honours), Monark University | Internship at QSpiders Ahmedabad