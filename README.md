# Employee Management System (EMS)

A desktop application for managing employee records, built with **Java** and **Swing**. Admins can sign in, add and edit full-time and part-time employees, browse and search the directory, view departments, and switch between light and dark themes. All data is saved to a local file, so it is still there the next time you open the app.

> Made by Aya, Mariam, Yara and Toka. <3

---

## Features

- **Login screen** with a split layout (login form + branding panel) and a quick exit button.
- **Dashboard** with a welcome message and shortcuts to the main tasks.
- **Add Employee**: create a full-time or part-time employee with name, age, position, department and pay details.
- **View Employees**: a table of all employees with:
  - live search by name,
  - department filter,
  - add, update and delete buttons,
  - a refresh button.
- **Departments**: an overview of each department and its employees.
- **Settings**: account information, appearance (light / dark mode) and session controls.
- **Light and dark themes**, switchable from the sidebar or the settings page.
- **Themed confirmation dialogs** for deleting an employee, logging out and exiting.
- **Automatic saving**: every add, update and delete is written to `employees.dat` immediately.

## Employee types

| Type | Fields | Salary |
|------|--------|--------|
| Full-time | Basic salary, bonus | `basic salary + bonus` |
| Part-time | Hourly pay rate, working hours | `hourly rate × hours` |

Departments: **IT**, **Human Resources**, **Finance**, **Marketing**, **Sales** (each has an ID such as `#01-IT`).

### Validation rules

- Name and position must contain **letters and spaces only** and cannot be empty.
- Age must be a positive number.
- Salary, bonus, hourly rate and hours cannot be negative.

---

## Requirements

- **JDK 8 or newer** (Java Development Kit, not just the JRE).
- No external libraries or build tools are needed.

## Getting started

### Option 1: Run from an IDE (easiest)

1. Open the project folder in IntelliJ IDEA, Eclipse, VS Code or NetBeans.
2. Make sure the **project root** (the folder that contains `src/` and `employees.dat`) is the working directory.
3. Run `src/Frontend/FrontendApp.java`.

### Option 2: Run from the command line

From the project root:

**macOS / Linux**

```bash
javac -d out $(find src -name "*.java")
java -cp out src.Frontend.FrontendApp
```

**Windows (Command Prompt)**

```bat
dir /s /b src\*.java > sources.txt
javac -d out @sources.txt
java -cp out src.Frontend.FrontendApp
```

> Always run the app **from the project root**. The data file (`employees.dat`) and the login background image (`src/Frontend/loginframe/login_bg.jpg`) are found relative to the folder you run from.

### Signing in

The login uses temporary demo credentials:

| Username | Password |
|----------|----------|
| `admin` | `admin123` |

(These are hard-coded in `LoginFrame.java` and are meant to be replaced with real authentication later.)

---

## Project structure

```
employee-management-system/
├── employees.dat                  # saved employee data (created automatically)
├── README.md
└── src/
    ├── Backend/
    │   ├── Employee/
    │   │   ├── Employee.java          # abstract base class (validation, ids)
    │   │   ├── FullTimeEmployee.java  # basic salary + bonus
    │   │   ├── PartTimeEmployee.java  # hourly rate x hours
    │   │   ├── EmployeeType.java      # Full_time / PART_TIME enum
    │   │   ├── EmployeeManager.java   # add, update, delete, search, filter, save/load
    │   │   └── Main.java              # console test of the backend and file saving
    │   ├── department/
    │   │   ├── Department.java
    │   │   └── DepartmentName.java
    │   └── FileDatabase/
    │       └── FileHandling.java      # reads/writes employees.dat
    └── Frontend/
        ├── FrontendApp.java           # application entry point
        ├── loginframe/                # login screen + background image
        ├── mainframe/                 # main window, sidebar, theme, buttons
        ├── dashboardpanel/            # dashboard and action cards
        ├── employeetablepanel/        # employee table, form, search, dialogs
        ├── departmentpanel/           # departments page
        └── settingspanel/             # settings page
```

## How it works

### Object-oriented design

- `Employee` is an **abstract class** holding the shared data (id, name, age, position, department) and validation. It declares `calculateSalary()` and `getType()`.
- `FullTimeEmployee` and `PartTimeEmployee` **inherit** from `Employee` and implement the salary calculation in their own way (polymorphism).
- `EmployeeManager` is the single place that stores the employee list and provides add, update, delete, search by id or name, and filter by department.

### File handling and persistence

- Employees are saved with Java **object serialization** to `employees.dat`.
- `EmployeeManager.saveToFile()` runs automatically after every add, update and delete.
- The file is written to a temporary file first and then moved into place, so a crash while saving does not corrupt your existing data.
- On startup, `EmployeeManager.loadFromFile()` loads the saved list. If the file does not exist, the app starts empty.
- Employee ids are automatic. After loading, the counter continues from the highest saved id, so ids are never reused or restarted at 1.

### Testing the backend without the UI

`src/Backend/Employee/Main.java` is a small console program that loads the data, creates sample employees on a first run, updates and deletes one, and then reloads the file to check that what is on disk matches what is in memory (it prints `PASS` or `FAIL`).

```bash
java -cp out src.Backend.employee.Main          # run the test
java -cp out src.Backend.employee.Main reset    # delete employees.dat to simulate a first launch
```

---

## Troubleshooting

- **The app starts with no employees.** `employees.dat` is read from the folder you run the app from. Run it from the project root.
- **The login screen is plain purple instead of showing the image.** `login_bg.jpg` was not found. Keep it in `src/Frontend/loginframe/` and run from the project root.
- **Compile error on macOS / Linux about `FileHandling.Java`.** The file extension is capitalised. Rename `FileHandling.Java` to `FileHandling.java`.
- **Package/folder name mismatch.** The folder is `Employee` but the package is `src.Backend.employee` (lowercase). Compiling all files together, as in the commands above, works fine. If your IDE complains, rename the folder to `employee`.

## Future improvements

- Replace the demo login with real authentication and hashed passwords.
- Add more user accounts and roles.
- Export employee data to CSV or PDF.
- Add a salary summary or reports page.

## Authors

Aya, Mariam, Yara and Toka.