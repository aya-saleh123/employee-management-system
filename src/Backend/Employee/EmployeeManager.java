
package src.Backend.employee;

import java.util.ArrayList;
import java.io.IOException;

import src.Backend.FileDatabase.*;
import src.Backend.department.*;

public class EmployeeManager {

    private static ArrayList<Employee> employees =
            new ArrayList<>();

    public static boolean addEmployee(Employee employee) {

        if (employee == null)
            return false;

        employees.add(employee);
        saveToFile();

        return true;
    }

    public static boolean updateEmployee(int id,String newName,int newAge,String newPosition,DepartmentName newDepartment,double value1,double value2) {

        Employee employee = searchById(id);

        if (employee == null || newDepartment == null)
            return false;

        try {
            
            Employee.validateName(newName);
            Employee.validateAge(newAge);
            Employee.validatePosition(newPosition);

            if (employee instanceof FullTimeEmployee) {

                FullTimeEmployee.validateBasicSalary(value1);
                FullTimeEmployee.validateBonus(value2);

            } else if (employee instanceof PartTimeEmployee) {

                PartTimeEmployee.validateHourlyPayRate(value1);
                PartTimeEmployee.validateHours(value2);
            }

        } catch (IllegalArgumentException e) {
            return false;
        }


        employee.setName(newName);
        employee.setAge(newAge);
        employee.setPosition(newPosition);

        employee.getDepartment().setDepartment(newDepartment);

        if (employee instanceof FullTimeEmployee) {

            FullTimeEmployee fullTime =
                    (FullTimeEmployee) employee;

            fullTime.setBasicSalary(value1);
            fullTime.setBonus(value2);

        } else if (employee instanceof PartTimeEmployee) {

            PartTimeEmployee partTime =
                    (PartTimeEmployee) employee;

            partTime.setHourlyPayRate(value1);
            partTime.setHours(value2);
        }

        saveToFile();

        return true;
    }

    public static Employee searchById(int id) {

        for (Employee employee : employees) {

            if (employee.getId() == id)
                return employee;
        }

        return null;
    }

    public static boolean deleteEmployee(int id) {

        Employee employee = searchById(id);

        if (employee == null)
            return false;

        employees.remove(employee);

        saveToFile();

        return true;
    }

    public static ArrayList<Employee> searchByName(String name) {

        ArrayList<Employee> employeesByName =
                new ArrayList<>();

        for (Employee employee : employees) {

            if (employee.getName().equalsIgnoreCase(name) || employee.getName().toLowerCase().contains(name.toLowerCase())) {
                employeesByName.add(employee);
            }
        }

        return employeesByName;
    }

    public static ArrayList<Employee> filterByDepartement(DepartmentName department) {

        ArrayList<Employee> employeesByDepartment = new ArrayList<>();

        for (Employee employee : employees) {

            if (employee.getDepartment().getDepartmentName().equals(department)) {

                employeesByDepartment.add(employee);
            }
        }

        return employeesByDepartment;
    }

    public static ArrayList<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }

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

        int maxId = 0;

        for (Employee employee : employees) {
            maxId = Math.max(maxId, employee.getId());
        }

        Employee.count = maxId + 1;
        return true;
    }
}
