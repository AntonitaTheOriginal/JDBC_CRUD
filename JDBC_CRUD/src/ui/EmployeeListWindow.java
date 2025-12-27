package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import dao.EmployeeDAO;
import java.sql.ResultSet;

public class EmployeeListWindow extends JFrame {

    JTable table;
    DefaultTableModel model;

    public EmployeeListWindow() {

        setTitle("Employee List");
        setSize(650, 400);
        setLocationRelativeTo(null);

        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{
                "ID", "Name", "Department",
                "Salary", "Join Date", "Retire Date"
        });

        table = new JTable(model);
        add(new JScrollPane(table));

        loadData();

        setVisible(true);
    }

    private void loadData() {
        try {
            EmployeeDAO dao = new EmployeeDAO();
            ResultSet rs = dao.getAllEmployees();

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("emp_id"),
                        rs.getString("emp_name"),
                        rs.getString("dept"),
                        rs.getDouble("salary"),
                        rs.getDate("join_date"),
                        rs.getDate("retire_date")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
