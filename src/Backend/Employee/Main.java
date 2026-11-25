package src.Backend.employee;

import java.io.File;
import java.util.ArrayList;

import src.Backend.department.DepartmentName;
import src.Backend.employee.Employee;
import src.Backend.employee.EmployeeManager;
import src.Backend.employee.FullTimeEmployee;
import src.Backend.employee.PartTimeEmployee;

public class Main {

    public static void main(String[] args) {
        // "reset" deletes the data file so you can test a first launch again
        if (args.length > 0 && args[0].equalsIgnoreCase("reset")) {
            System.out.println("employees.dat deleted: " + new File("employees.dat").delete());
            return;
        }

        // 1. startup: load whatever was saved last time (empty if no file)
        boolean ok = EmployeeManager.loadFromFile();
        ArrayList<Employee> list = EmployeeManager.getAllEmployees();
        System.out.println("Load ok = " + ok + ", employees loaded = " + list.size());
        printAll("Loaded at startup");

        if (list.isEmpty()) {
            // 2a. first run: add, update and delete (each one saves automatically)
            System.out.println("\nNo saved data -> creating sample employees...");
            new FullTimeEmployee("Ahmed Ali", 30, "Engineer", DepartmentName.IT, 15000, 2000);
            new PartTimeEmployee("Sara Hassan", 25, "Designer", DepartmentName.Sales, 100, 80);
            new FullTimeEmployee("Omar Said", 40, "Accountant", DepartmentName.Finance, 8000, 500);

            EmployeeManager.updateEmployee(2, "Sara Hassan", 26, "Designer", DepartmentName.Marketing, 120, 90);
            EmployeeManager.deleteEmployee(3);
            System.out.println("Added 3, updated id 2, deleted id 3.");
        } else {
            // 2b. later runs: add one more to prove ids continue instead of restarting at 1
            int highest = 0;
            for (Employee e : list)
                highest = Math.max(highest, e.getId());
            Employee added = new PartTimeEmployee("Newcomer", 22, "Tester", DepartmentName.IT, 50, 10);
            System.out.println("\nAdded a new employee: id " + added.getId()
                    + " (highest id before was " + highest + ")");
        }
        printAll("Current state");

        // 3. check: reload from the file and compare with what is in memory right now.
        //    This only passes if add/update/delete really saved and nothing was lost.
        String before = snapshot();
        EmployeeManager.loadFromFile();
        String after = snapshot();
        System.out.println("\nRound trip (reload from file == memory): " + (before.equals(after) ? "PASS" : "FAIL"));
        if (!before.equals(after)) {
            System.out.println("Expected:\n" + before + "\nGot:\n" + after);
            System.out.println("Check that add/update/delete call saveToFile().");
        }
        System.out.println("\nRun the program again to see the data come back from employees.dat.");
    }

    private static void printAll(String title) {
        System.out.println("\n--- " + title + " ---");
        String s = snapshot();
        System.out.println(s.isEmpty() ? "(no employees)" : s);
    }

    private static String snapshot() {
        StringBuilder sb = new StringBuilder();
        for (Employee e : EmployeeManager.getAllEmployees()) {
            if (sb.length() > 0) sb.append("\n");
            sb.append(describe(e));
        }
        return sb.toString();
    }

    private static String describe(Employee e) {
        String extra = "";
        if (e instanceof FullTimeEmployee) {
            FullTimeEmployee f = (FullTimeEmployee) e;
            extra = "basic=" + f.getBasicSalary() + " bonus=" + f.getBonus();
        } else if (e instanceof PartTimeEmployee) {
            PartTimeEmployee p = (PartTimeEmployee) e;
            extra = "rate=" + p.getHourlyPayRate() + " hours=" + p.getHours();
        }
        return "#" + e.getId() + " " + e.getClass().getSimpleName() + " | " + e.getName()
                + " | age " + e.getAge() + " | " + e.getPosition()
                + " | " + e.getDepartment().getDepartmentName()
                + " | " + extra + " | salary=" + e.calculateSalary();
    }
}