package main;

import dao.EmployeeDAO;

public class MainApp {

    public static void main(String[] args) throws Exception {

        EmployeeDAO dao = new EmployeeDAO();

        // --- CREATE ---
        dao.insertEmployee("Antonita", "IT");
        dao.insertEmployee("John", "Finance");

        // --- READ ALL ---
        System.out.println("\nAll Employees:");
        dao.getAllEmployees();

        // --- RETRIEVE BY ID ---
        System.out.println("\nRetrieve Employee with ID 1:");
        dao.getEmployeeById(1);

        // --- UPDATE DEPARTMENT ---
        System.out.println("\nUpdate Employee 1 Department to HR:");
        dao.updateEmployee(1, "HR");
        dao.getEmployeeById(1); // Verify update

        // --- EDIT NAME AND DEPARTMENT ---
        System.out.println("\nEdit Employee 2 Name and Department:");
        dao.editEmployee(2, "John Smith", "Marketing");
        dao.getEmployeeById(2); // Verify edit

        // --- DELETE ---
        System.out.println("\nDelete Employee 1:");
        dao.deleteEmployee(1);
        dao.getAllEmployees(); // Verify deletion
    }
}
