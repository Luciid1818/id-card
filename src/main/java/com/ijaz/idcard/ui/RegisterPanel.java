package com.ijaz.idcard.ui;

import com.ijaz.idcard.database.DatabaseManager;
import com.ijaz.idcard.model.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class RegisterPanel extends JPanel {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton registerButton;
    private JButton backButton;
    private CardLayout cardLayout;
    private JPanel parentPanel;

    public RegisterPanel(CardLayout cardLayout, JPanel parentPanel) {
        this.cardLayout = cardLayout;
        this.parentPanel = parentPanel;
        initializeComponents();
        setupLayout();
        setupListeners();
    }

    private void initializeComponents() {
        setBackground(new Color(26, 32, 46));

        usernameField = new JTextField(20);
        usernameField.setBackground(new Color(45, 55, 72));
        usernameField.setForeground(new Color(224, 230, 237));
        usernameField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(74, 85, 104), 2),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));

        passwordField = new JPasswordField(20);
        passwordField.setBackground(new Color(45, 55, 72));
        passwordField.setForeground(new Color(224, 230, 237));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(74, 85, 104), 2),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));

        registerButton = createStyledButton("Create Account");
        backButton = createStyledButton("Back to Login");
        backButton.setBackground(new Color(108, 117, 125));
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(new Color(79, 172, 254));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setPreferredSize(new Dimension(200, 45));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(0, 242, 254));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(79, 172, 254));
            }
        });

        return button;
    }

    private void setupLayout() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // Logo
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        add(createLogoPanel(), gbc);

        // Title
        gbc.gridy = 1;
        add(createTitlePanel(), gbc);

        // Username field
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        add(new JLabel("Username:"), gbc);
        gbc.gridy = 3;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(usernameField, gbc);

        // Password field
        gbc.gridy = 4;
        gbc.fill = GridBagConstraints.NONE;
        add(new JLabel("Password:"), gbc);
        gbc.gridy = 5;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(passwordField, gbc);

        // Register button
        gbc.gridy = 6;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        add(registerButton, gbc);

        // Back button
        gbc.gridy = 7;
        add(backButton, gbc);
    }

    private JPanel createLogoPanel() {
        JPanel logoPanel = new JPanel();
        logoPanel.setBackground(new Color(26, 32, 46));
        logoPanel.setLayout(new BorderLayout());

        JLabel logo = new JLabel("Register", SwingConstants.CENTER);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 64));
        logo.setForeground(new Color(79, 172, 254));
        logoPanel.add(logo, BorderLayout.CENTER);

        return logoPanel;
    }

    private JPanel createTitlePanel() {
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(26, 32, 46));

        JLabel title = new JLabel("Create Account", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Register to access the ID card generator", SwingConstants.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitle.setForeground(new Color(160, 174, 192));

        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(10));
        titlePanel.add(subtitle);

        return titlePanel;
    }

    private void setupListeners() {
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                register();
            }
        });

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(parentPanel, "login");
            }
        });
    }

    private void register() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            showMessage("Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (password.length() < 4) {
            showMessage("Password must be at least 4 characters long", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            DatabaseManager db = DatabaseManager.getInstance();

            if (db.userExists(username)) {
                showMessage("Username already exists", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            User newUser = new User(
                    String.valueOf(System.currentTimeMillis()),
                    username,
                    password,
                    LocalDateTime.now());

            if (db.createUser(newUser)) {
                showMessage("Account created successfully! Redirecting to login...", "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                clearFields();

                // Pass the new user to the form panel for later use
                for (Component comp : parentPanel.getComponents()) {
                    if (comp instanceof FormPanel) {
                        ((FormPanel) comp).setCurrentUser(newUser);
                        break;
                    }
                }

                Timer timer = new Timer(2000, new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        cardLayout.show(parentPanel, "login");
                    }
                });
                timer.setRepeats(false);
                timer.start();
            } else {
                showMessage("Failed to create account", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            showMessage("Database error occurred", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        usernameField.setText("");
        passwordField.setText("");
    }

    private void showMessage(String message, String title, int messageType) {
        JOptionPane.showMessageDialog(this, message, title, messageType);
    }
}
