package ui;

import javax.swing.*;
import java.awt.event.*;

public class DepartmentReportInput extends JFrame {

    private JTextField txtDept;3

    public DepartmentReportInput() {
        setTitle("Department Report");
        setSize(300, 200);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel lbl = new JLabel("Enter Department:");
        lbl.setBounds(20, 30, 120, 25);

        txtDept = new JTextField();
        txtDept.setBounds(150, 30, 120, 25);

        JButton btnShow = new JButton("Show Report");
        btnShow.setBounds(80, 80, 120, 30);

        add(lbl);
        add(txtDept);
        add(btnShow);

        btnShow.addActionListener(e -> showReport());

        setVisible(true);
    }

    private void showReport() {
        String dept = txtDept.getText().trim();
        if (!dept.isEmpty()) {
            new ReportTable("SELECT * FROM employee WHERE department = '" + dept + "'");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Enter a department!");
        }
    }
}
