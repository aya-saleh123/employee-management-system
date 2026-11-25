package src.Backend.employee;

import java.util.ArrayList;

import src.Backend.FileDatabase.*;
import src.Backend.department.*;
import src.Backend.employee.Employee;
import src.Backend.employee.FullTimeEmployee;
import src.Backend.employee.PartTimeEmployee;

import java.io.IOException;

public class EmployeeManager {
    // list of employees
    private static ArrayList<Employee> employees = new ArrayList<>();

    // function that adds an employee to the list
    public static boolean addEmployee(Employee employee) {
        if (employee == null)
            return false;
        employees.add(employee);
        saveToFile();
        return true;
    }
    // update an employee

    public static boolean updateEmployee(int id, String newName, int newAge, String newPosition,
            DepartmentName newDepartment, double value1, double value2) {
        Employee employee = searchById(id);

        if (employee == null)
            return false;

        boolean allUpdated = true;

        try {
            employee.setAge(newAge);
        } catch (IllegalArgumentException e) {
            allUpdated = false;
        }

        try {
            employee.setName(newName);
        } catch (IllegalArgumentException e) {
            allUpdated = false;
        }

        try {
            employee.setPosition(newPosition);
        } catch (IllegalArgumentException e) {
            allUpdated = false;
        }

        try {
            employee.getDepartment().setDepartment(newDepartment);
        } catch (IllegalArgumentException e) {
            allUpdated = false;
        }

        if (employee instanceof FullTimeEmployee) {
            FullTimeEmployee fullTime = (FullTimeEmployee) employee;

            try {
                fullTime.setBasicSalary(value1);
            } catch (IllegalArgumentException e) {
                allUpdated = false;
            }

            try {
                fullTime.setBonus(value2);
            } catch (IllegalArgumentException e) {
                allUpdated = false;
            }
        } else if (employee instanceof PartTimeEmployee) {
            PartTimeEmployee partTime = (PartTimeEmployee) employee;

            try {
                partTime.setHourlyPayRate(value1);
            } catch (IllegalArgumentException e) {
                allUpdated = false;
            }

            try {
                partTime.setHours(value2);
            } catch (IllegalArgumentException e) {
                allUpdated = false;
            }
        }
        saveToFile();
        return allUpdated;
    }

    // search by ID
    public static Employee searchById(int id) {
        for (Employee employee : employees) {
            if (employee.getId() == id)
                return employee;
        }
        return null;
    }

    // Delete Employee
    public static boolean deleteEmployee(int id) {
        Employee employee = searchById(id);
        if (employee == null)
            return false;
        int index = employees.indexOf(employee);
        employees.remove(index);
        saveToFile();
        return true;
    }

    // search by name
    public static ArrayList<Employee> searchByName(String name) {
        ArrayList<Employee> employeesByName = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getName().equalsIgnoreCase(name)
                    || employee.getName().toLowerCase().contains(name.toLowerCase())) {
                employeesByName.add(employee);
            }
        }
        return employeesByName;
    }

    // Filter by departement
    public static ArrayList<Employee> filterByDepartement(DepartmentName department) {
        ArrayList<Employee> employeesByDepartment = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getDepartment().getDepartmentName().equals(department)) {
                employeesByDepartment.add(employee);
            }
        }
        return employeesByDepartment;

    }

    // get a copy of the list of all employees
    public static ArrayList<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }

    // get employees count
    public int getEmployeeCount() {
        return employees.size();
    }

    public static boolean saveToFile() {
        try {
            FileHandling.saveEmployees(employees);
            return true;
        } catch (IOException e) {
            System.err.println("Could not save employees: " + e.getMessage());
            return false;
        }
    }

    public static boolean loadFromFile() {
        try {
            employees = FileHandling.loadEmployees();
        } catch (IOException e) {
            System.err.println("Could not load employees: " + e.getMessage());
            employees = new ArrayList<>();
            return false;
        }
        // static id counter isn't serialized: continue after the highest saved id
        int maxId = 0;
        for (Employee e : employees)
            maxId = Math.max(maxId, e.getId());
        Employee.count = maxId + 1;
        return true;
    }

}
