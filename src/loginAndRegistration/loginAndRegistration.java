package loginAndRegistration;

import javax.swing.*;
import java.awt.*;

public class loginAndRegistration extends JFrame {

    // Registration text fields
    JTextField txtFirstName, txtLastName, txtUsername, txtCell;
    JPasswordField txtPassword;

    // Login text fields
    JTextField loginUsername;
    JPasswordField loginPassword;

    // Variables to store one user's details
    String savedFirstName, savedLastName, savedUsername, savedPassword, savedCell;

    // Panels for registration and login
    JPanel registerPanel, loginPanel;

    // Constructor (runs when the program starts)
    public loginAndRegistration() {
        setTitle("Login and Registration");   // Title of the window
        setSize(400, 350);                    // Set size of the window
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Close program when window closes
        setLocationRelativeTo(null);          // Center the window on screen

        // Show registration form first
        showRegistrationForm();
    }

    // --- Registration Form ---
    private void showRegistrationForm() {
        registerPanel = new JPanel();
        registerPanel.setLayout(new GridLayout(7, 2, 5, 5)); // 7 rows, 2 columns

        // Create text fields
        txtFirstName = new JTextField();
        txtLastName = new JTextField();
        txtUsername = new JTextField();
        txtPassword = new JPasswordField();
        txtCell = new JTextField();

        JButton btnRegister = new JButton("Register"); // Register button

        // Add labels and text fields
        registerPanel.add(new JLabel("First Name:"));
        registerPanel.add(txtFirstName);

        registerPanel.add(new JLabel("Last Name:"));
        registerPanel.add(txtLastName);

        registerPanel.add(new JLabel("Username:"));
        registerPanel.add(txtUsername);

        registerPanel.add(new JLabel("Password:"));
        registerPanel.add(txtPassword);

        registerPanel.add(new JLabel("Cellphone:"));
        registerPanel.add(txtCell);

        // Empty label to fill grid space
        registerPanel.add(new JLabel(""));
        registerPanel.add(btnRegister);

        // Add registration panel to window
        add(registerPanel);
        setVisible(true);

        // Action for Register button
        btnRegister.addActionListener(e -> registerUser());
    }

    // --- Login Form ---
    private void showLoginForm() {
        // Remove registration panel from window
        remove(registerPanel);

        loginPanel = new JPanel();
        loginPanel.setLayout(new GridLayout(4, 2, 5, 5)); // 4 rows, 2 columns

        // Create login fields
        loginUsername = new JTextField();
        loginPassword = new JPasswordField();

        JButton btnLogin = new JButton("Login"); // Login button

        // Add labels and fields
        loginPanel.add(new JLabel("Username:"));
        loginPanel.add(loginUsername);

        loginPanel.add(new JLabel("Password:"));
        loginPanel.add(loginPassword);

        // Empty label
        loginPanel.add(new JLabel(""));
        loginPanel.add(btnLogin);

        // Add login panel to window
        add(loginPanel);
        revalidate(); // Refresh the frame
        repaint();

        // Action for Login button
        btnLogin.addActionListener(e -> loginUser());
    }

    // --- Handle Registration ---
    private void registerUser() {
        // Get text from fields
        savedFirstName = txtFirstName.getText().trim();
        savedLastName = txtLastName.getText().trim();
        savedUsername = txtUsername.getText().trim();
        savedPassword = new String(txtPassword.getPassword());
        savedCell = txtCell.getText().trim();

        // Check if any field is empty
        if (savedFirstName.isEmpty() || savedLastName.isEmpty() || savedUsername.isEmpty() ||
            savedPassword.isEmpty() || savedCell.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields!");
            return; // Stop here if fields are empty
        }

        // Check cellphone number (must start with 0 and be 10 digits)
        if (!savedCell.matches("0[0-9]{9}")) {
            JOptionPane.showMessageDialog(this, "Enter a valid SA cellphone number (e.g. 0821234567).");
            return; // Stop if phone number is wrong
        }

        // If registration is successful
        JOptionPane.showMessageDialog(this, "Registration Successful! Now login.");

        // Show login form
        showLoginForm();
    }

    // --- FOR LOGIN ---
    private void loginUser() {
        // Get login details
        String user = loginUsername.getText().trim();
        String pass = new String(loginPassword.getPassword());

        // Check if they match saved registration details
        if (user.equals(savedUsername) && pass.equals(savedPassword)) {
            JOptionPane.showMessageDialog(this, "Login Successful! Welcome " + savedFirstName + " " + "savedLastName "+  "it is great to see you");
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Username or Password.");
        }
    }

    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new loginAndRegistration());
    }
}