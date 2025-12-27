package ui;

import javax.swing.*;

public class HomePage extends JFrame {

    public HomePage(String role) {

        setTitle("Home");
        setSize(400, 300);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton btnEmployee = new JButton("Employee Entry");
        JButton btnList = new JButton("List Employees");
        JButton btnReports = new JButton("Reports");

        btnEmployee.setBounds(100, 40, 200, 30);
        btnList.setBounds(100, 90, 200, 30);
        btnReports.setBounds(100, 140, 200, 30);

        add(btnEmployee);
        add(btnList);
        add(btnReports);

        // ROLE BASED ACCESS
        if (role.equals("ENTRY")) {
            btnReports.setEnabled(false);
        }

        if (role.equals("REPORT")) {
            btnEmployee.setEnabled(false);
            btnList.setEnabled(false);
        }

        btnEmployee.addActionListener(e ->
                new EmployeeForm(true)); // Entry allowed

        btnList.addActionListener(e ->
                new EmployeeListWindow());

        btnReports.addActionListener(e ->
                new ReportsWindow());

        setVisible(true);
    }
}
