package ui;

import javax.swing.*;
import dao.EmployeeDAO;

public class EmployeeForm extends JFrame {

    private JTextField txtName, txtDept, txtSalary;

    public EmployeeForm(boolean allowList) {

        setTitle("Employee Management System");
        setSize(550, 380);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        int x1 = 60, x2 = 200, y = 60, gap = 35;

        addLabel("Name:", x1, y);
        txtName = addField(x2, y);

        y += gap;
        addLabel("Department:", x1, y);
        txtDept = addField(x2, y);

        y += gap;
        addLabel("Salary:", x1, y);
        txtSalary = addField(x2, y);

        JButton btnAdd = new JButton("Add Employee");
        btnAdd.setBounds(40, 220, 140, 30);
        add(btnAdd);

        JButton btnUpdate = new JButton("Update Employee");
        btnUpdate.setBounds(195, 220, 150, 30);
        add(btnUpdate);

        JButton btnDelete = new JButton("Delete Employee");
        btnDelete.setBounds(360, 220, 150, 30);
        add(btnDelete);

        JButton btnList = new JButton("List Employees");
        btnList.setBounds(195, 265, 150, 30);
        add(btnList);

        if (!allowList) {
            btnList.setEnabled(false);
        }

        EmployeeDAO dao = new EmployeeDAO();

        // ADD
        btnAdd.addActionListener(e -> {
            try {
                dao.insertEmployee(
                        txtName.getText(),
                        txtDept.getText(),
                        Double.parseDouble(txtSalary.getText())
                );
                JOptionPane.showMessageDialog(this,
                        "Employee Added Successfully");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        ex.getMessage());
            }
        });

        // UPDATE
        btnUpdate.addActionListener(e -> {
            try {
                int id = Integer.parseInt(
                        JOptionPane.showInputDialog("Enter Employee ID")
                );
                dao.updateEmployee(
                        id,
                        txtDept.getText(),
                        Double.parseDouble(txtSalary.getText())
                );
                JOptionPane.showMessageDialog(this,
                        "Employee Updated");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        ex.getMessage());
            }
        });

        // DELETE
        btnDelete.addActionListener(e -> {
            try {
                int id = Integer.parseInt(
                        JOptionPane.showInputDialog("Enter Employee ID")
                );
                dao.deleteEmployee(id);
                JOptionPane.showMessageDialog(this,
                        "Employee Deleted");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        ex.getMessage());
            }
        });

        // LIST → NEW WINDOW
        btnList.addActionListener(e -> new EmployeeListWindow());

        setVisible(true);
    }

    private void addLabel(String text, int x, int y) {
        JLabel lbl = new JLabel(text);
        lbl.setBounds(x, y, 120, 25);
        add(lbl);
    }

    private JTextField addField(int x, int y) {
        JTextField tf = new JTextField();
        tf.setBounds(x, y, 220, 25);
        add(tf);
        return tf;
    }

    public static void main(String[] args) {
        new EmployeeForm(true); // ADMIN
    }
}
