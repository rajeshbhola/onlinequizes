package com.onlinequiz.ui;

import com.onlinequiz.model.Student;
import com.onlinequiz.service.StudentService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginPanel extends JPanel {
    private final MainFrame mainFrame;
    private final StudentService studentService = new StudentService();

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JTextField displayNameField;
    private JLabel displayNameLabel;
    private JButton loginBtn;
    private JButton registerBtn;
    private JButton toggleBtn;
    private JLabel statusLabel;
    private boolean isRegisterMode = false;

    public LoginPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new GridBagLayout());
        setBackground(new Color(245, 245, 250));
        buildUI();
    }

    private void buildUI() {
        JPanel card = new JPanel();
        card.setLayout(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 210), 1),
                new EmptyBorder(40, 50, 40, 50)));
        card.setPreferredSize(new Dimension(420, 400));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel titleLabel = new JLabel("Online Quiz System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        titleLabel.setForeground(new Color(50, 50, 120));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        card.add(titleLabel, gbc);

        JLabel subtitleLabel = new JLabel("Sign in to continue", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitleLabel.setForeground(Color.GRAY);
        gbc.gridy = 1;
        card.add(subtitleLabel, gbc);

        // Username
        gbc.gridwidth = 1; gbc.gridy = 2; gbc.gridx = 0;
        card.add(new JLabel("Username:"), gbc);
        usernameField = new JTextField(18);
        usernameField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        gbc.gridx = 1;
        card.add(usernameField, gbc);

        // Password
        gbc.gridy = 3; gbc.gridx = 0;
        card.add(new JLabel("Password:"), gbc);
        passwordField = new JPasswordField(18);
        passwordField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        gbc.gridx = 1;
        card.add(passwordField, gbc);

        // Display Name (hidden by default)
        gbc.gridy = 4; gbc.gridx = 0;
        displayNameLabel = new JLabel("Display Name:");
        displayNameLabel.setVisible(false);
        card.add(displayNameLabel, gbc);
        displayNameField = new JTextField(18);
        displayNameField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        displayNameField.setVisible(false);
        gbc.gridx = 1;
        card.add(displayNameField, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        buttonPanel.setBackground(Color.WHITE);
        loginBtn = new StyledButton("Login", new Color(50, 50, 120));
        registerBtn = new StyledButton("Register", new Color(34, 139, 34));
        registerBtn.setVisible(false);
        buttonPanel.add(loginBtn);
        buttonPanel.add(registerBtn);
        gbc.gridy = 5; gbc.gridx = 0; gbc.gridwidth = 2;
        card.add(buttonPanel, gbc);

        // Toggle link
        toggleBtn = new JButton("Don't have an account? Register");
        toggleBtn.setBorderPainted(false);
        toggleBtn.setContentAreaFilled(false);
        toggleBtn.setForeground(new Color(50, 50, 180));
        toggleBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        toggleBtn.setFont(new Font("SansSerif", Font.PLAIN, 12));
        gbc.gridy = 6;
        card.add(toggleBtn, gbc);

        // Status
        statusLabel = new JLabel(" ", SwingConstants.CENTER);
        statusLabel.setForeground(Color.RED);
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        gbc.gridy = 7;
        card.add(statusLabel, gbc);

        add(card);

        // Actions
        loginBtn.addActionListener(e -> handleLogin());
        registerBtn.addActionListener(e -> handleRegister());
        toggleBtn.addActionListener(e -> toggleMode());

        // Enter key triggers login/register
        passwordField.addActionListener(e -> {
            if (isRegisterMode) handleRegister(); else handleLogin();
        });
        displayNameField.addActionListener(e -> handleRegister());
    }


    private void toggleMode() {
        isRegisterMode = !isRegisterMode;
        displayNameLabel.setVisible(isRegisterMode);
        displayNameField.setVisible(isRegisterMode);
        loginBtn.setVisible(!isRegisterMode);
        registerBtn.setVisible(isRegisterMode);
        toggleBtn.setText(isRegisterMode
                ? "Already have an account? Login"
                : "Don't have an account? Register");
        statusLabel.setText(" ");
    }

    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        if (username.isEmpty() || password.isEmpty()) {
            statusLabel.setText("Please fill in all fields.");
            return;
        }
        Student student = studentService.login(username, password);
        if (student == null) {
            statusLabel.setText("Invalid username or password.");
            return;
        }
        onLoginSuccess(student);
    }

    private void handleRegister() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String displayName = displayNameField.getText().trim();
        if (username.isEmpty() || password.isEmpty() || displayName.isEmpty()) {
            statusLabel.setText("Please fill in all fields.");
            return;
        }
        Student student = studentService.register(username, password, displayName);
        if (student == null) {
            statusLabel.setText("Username already taken.");
            return;
        }
        onLoginSuccess(student);
    }

    private void onLoginSuccess(Student student) {
        mainFrame.setCurrentStudent(student);
        usernameField.setText("");
        passwordField.setText("");
        displayNameField.setText("");
        statusLabel.setText(" ");
        mainFrame.getQuizListPanel().refresh();
        mainFrame.showPanel("QUIZ_LIST");
    }
}
