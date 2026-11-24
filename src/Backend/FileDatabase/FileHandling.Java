package src.Backend.FileDatabase;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;

import src.Backend.employee.Employee;

public class FileHandling {
    private static final String FILE_NAME = "employees.dat";

    public static void saveEmployees(ArrayList<Employee> employees) throws IOException {
        Path target = Paths.get(FILE_NAME);
        Path temp = Paths.get(FILE_NAME + ".tmp");
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(temp))) {
            out.writeObject(employees);
        }
        // replace the old file only after the new one is fully written
        Files.move(temp, target, StandardCopyOption.REPLACE_EXISTING);
    }

    @SuppressWarnings("unchecked")
    public static ArrayList<Employee> loadEmployees() throws IOException {
        Path file = Paths.get(FILE_NAME);
        if (!Files.exists(file))                 // first launch: start empty
            return new ArrayList<>();
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(file))) {
            return (ArrayList<Employee>) in.readObject();
        } catch (ClassNotFoundException | ClassCastException e) {
            throw new IOException("Data file has an unexpected format", e);
        }
    }
}