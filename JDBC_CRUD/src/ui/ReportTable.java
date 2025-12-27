package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class ReportTable extends JFrame {

    public ReportTable(ResultSet rs) {

        setTitle("Employee Report");
        setSize(800, 400);
        setLocationRelativeTo(null);

        DefaultTableModel model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{
            "ID", "Name", "Department", "Salary", "Join Date", "Retire Date"
        });

        JTable table = new JTable(model);
        add(new JScrollPane(table));

        try {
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
            JOptionPane.showMessageDialog(this, e.getMessage());
        }

        setVisible(true);
    }
}
