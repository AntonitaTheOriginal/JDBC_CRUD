package ui;

import javax.swing.*;
import java.sql.*;
import db.DBConnection;

public class LoginForm extends JFrame {

    JTextField txtUser;
    JPasswordField txtPass;

    public LoginForm() {
        setTitle("Login");
        setSize(300, 200);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel l1 = new JLabel("Username:");
        JLabel l2 = new JLabel("Password:");

        txtUser = new JTextField();
        txtPass = new JPasswordField();

        JButton btnLogin = new JButton("Login");

        l1.setBounds(30, 30, 80, 25);
        txtUser.setBounds(120, 30, 120, 25);

        l2.setBounds(30, 70, 80, 25);
        txtPass.setBounds(120, 70, 120, 25);

        btnLogin.setBounds(90, 110, 100, 30);

        add(l1); add(txtUser);
        add(l2); add(txtPass);
        add(btnLogin);

        btnLogin.addActionListener(e -> login());

        setVisible(true);
    }

    private void login() {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT role FROM users WHERE username=? AND password=?")) {

            ps.setString(1, txtUser.getText());
            ps.setString(2, new String(txtPass.getPassword()));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String role = rs.getString("role");
                openModules(role);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Login");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void openModules(String role) {
        new HomePage(role);
    }

    public static void main(String[] args) {
        new LoginForm(); // Launch the login form
    }

}
