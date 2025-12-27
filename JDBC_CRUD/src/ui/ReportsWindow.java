package ui;

import javax.swing.*;
import dao.EmployeeDAO;

public class ReportsWindow extends JFrame {

    EmployeeDAO dao = new EmployeeDAO();

    public ReportsWindow() {

        setTitle("Reports");
        setSize(400, 350);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JButton r1 = new JButton("All Employees");
        JButton r2 = new JButton("Salary > 50000");
        JButton r3 = new JButton("Dept Wise");
        JButton r4 = new JButton("Retiring This Month");
        JButton r5 = new JButton("Joined This Year");

        r1.setBounds(80, 30, 230, 30);
        r2.setBounds(80, 70, 230, 30);
        r3.setBounds(80, 110, 230, 30);
        r4.setBounds(80, 150, 230, 30);
        r5.setBounds(80, 190, 230, 30);

        add(r1);
        add(r2);
        add(r3);
        add(r4);
        add(r5);

        // ✅ Correct Actions

        r1.addActionListener(e -> {
            try {
                new ReportTable(dao.getAllEmployees());
            } catch (Exception ex) {
                showError(ex);
            }
        });

        r2.addActionListener(e -> {
            try {
                new ReportTable(dao.getHighSalaryEmployees());
            } catch (Exception ex) {
                showError(ex);
            }
        });

        r3.addActionListener(e -> {
            try {
                String dept = JOptionPane.showInputDialog(this, "Enter Department:");
                if (dept != null && !dept.isEmpty()) {
                    new ReportTable(dao.getEmployeesByDept(dept));
                }
            } catch (Exception ex) {
                showError(ex);
            }
        });

        r4.addActionListener(e -> {
            try {
                new ReportTable(dao.getRetiringThisMonth());
            } catch (Exception ex) {
                showError(ex);
            }
        });

        r5.addActionListener(e -> {
            try {
                new ReportTable(dao.getJoinedThisYear());
            } catch (Exception ex) {
                showError(ex);
            }
        });

        setVisible(true);
    }

    private void showError(Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
}
