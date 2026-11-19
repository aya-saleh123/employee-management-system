package src.backend.employee;

import java.util.ArrayList;

import src.department.*;

public class EmployeeManager {
    // list of employees
    private static ArrayList<Employee> employees = new ArrayList<>();
    // function that adds an employee to the list
    public static boolean addEmployee(Employee employee)
    {
        if(employee == null)
            return false;
        employees.add(employee);
        return true;
    }
    //update an employee
    public static boolean updateEmployee(int id,String newName,int newAge,String newPosition,DepartmentName newDepartment ,double value1,double value2) 
    {
        Employee employee = searchById(id);
        if(employee == null)
            return false;
        employee.setAge(newAge);
        employee.setName(newName);
        employee.setPosition(newPosition);
        employee.getDepartment().setDepartment(newDepartment);
        if (employee instanceof FullTimeEmployee) 
        {
            FullTimeEmployee fullTime = (FullTimeEmployee) employee;
            fullTime.setBasicSalary(value1);
            fullTime.setBonus(value2);
        }   
        else if (employee instanceof PartTimeEmployee) 
        {
            PartTimeEmployee partTime = (PartTimeEmployee) employee;
            partTime.setHourlyPayRate(value1);
            partTime.setHours(value2);
        }

        return true;
    }

    //search by ID
    public static Employee searchById(int id)
    {
        for(Employee employee : employees)
        {
            if(employee.getId() == id)
                return employee;
        }
        return null;
    }

    //Delete Employee
    public static boolean deleteEmployee(int id)
    {
        Employee employee = searchById(id);
        if(employee == null)
            return false;
        int index = employees.indexOf(employee);
        employees.remove(index);
        return true;
    }
    // search by name
    public static ArrayList<Employee> searchByName(String name)
    {
        ArrayList<Employee> employeesByName = new ArrayList<>();
        for(Employee employee : employees)
        {
            if (employee.getName().equalsIgnoreCase(name) || employee.getName().toLowerCase().contains(name.toLowerCase()))
            {
                employeesByName.add(employee);
            }
        }
        return employeesByName;
    }

    // Filter by departement 
    public static ArrayList<Employee> filterByDepartement(DepartmentName department)
    {
        ArrayList<Employee> employeesByDepartment = new ArrayList<>();
        for(Employee employee: employees)
        {
            if(employee.getDepartment().getDepartmentName().equals(department))
            {
                employeesByDepartment.add(employee);
            }
        }
        return employeesByDepartment;

    }

    //get list of all employees
    public static ArrayList<Employee> getAllEmployees()
    {
        return employees;
    }
    // get employees count 
    public int getEmployeeCount()
    {
        return employees.size();
    }

    

}
