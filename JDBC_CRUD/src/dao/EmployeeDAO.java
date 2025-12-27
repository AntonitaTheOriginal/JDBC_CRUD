package dao;

import java.sql.*;
import db.DBConnection;

public class EmployeeDAO {

    // =========================
    // CRUD OPERATIONS
    // =========================

    // INSERT
    public void insertEmployee(String name, String dept, double salary)
            throws Exception {

        String sql =
            "INSERT INTO employee (emp_name, dept, salary, join_date, retire_date) " +
            "VALUES (?, ?, ?, CURRENT_DATE, CURRENT_DATE + INTERVAL '30 years')";

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, name);
        ps.setString(2, dept);
        ps.setDouble(3, salary);

        ps.executeUpdate();
        con.close();
    }

    // UPDATE
    public void updateEmployee(int id, String dept, double salary)
            throws Exception {

        String sql =
            "UPDATE employee SET dept = ?, salary = ? WHERE emp_id = ?";

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, dept);
        ps.setDouble(2, salary);
        ps.setInt(3, id);

        ps.executeUpdate();
        con.close();
    }

    // DELETE
    public void deleteEmployee(int id) throws Exception {

        String sql = "DELETE FROM employee WHERE emp_id = ?";

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }

    // =========================
    // REPORTS
    // =========================

    // 1. All Employees
    public ResultSet getAllEmployees() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        return st.executeQuery("SELECT * FROM employee ORDER BY emp_id");
    }

    // 2. Salary > 50000
    public ResultSet getHighSalaryEmployees() throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps =
            con.prepareStatement(
                "SELECT * FROM employee WHERE salary > ?");
        ps.setDouble(1, 50000);
        return ps.executeQuery();
    }

    // 3. Dept-wise
    public ResultSet getEmployeesByDept(String dept) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps =
            con.prepareStatement(
                "SELECT * FROM employee WHERE dept = ?");
        ps.setString(1, dept);
        return ps.executeQuery();
    }

    // 4. Retiring this month
    public ResultSet getRetiringThisMonth() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        return st.executeQuery(
            "SELECT * FROM employee " +
            "WHERE EXTRACT(MONTH FROM retire_date) = EXTRACT(MONTH FROM CURRENT_DATE)"
        );
    }

    // 5. Joined this year
    public ResultSet getJoinedThisYear() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        return st.executeQuery(
            "SELECT * FROM employee " +
            "WHERE EXTRACT(YEAR FROM join_date) = EXTRACT(YEAR FROM CURRENT_DATE)"
        );
    }
}
