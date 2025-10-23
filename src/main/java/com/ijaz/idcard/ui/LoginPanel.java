package com.ijaz.idcard.ui;

import com.ijaz.idcard.database.DatabaseManager;
import com.ijaz.idcard.model.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class LoginPanel extends JPanel {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton registerButton;
    private JButton skipButton;
    private CardLayout cardLayout;
    private JPanel parentPanel;
    private User currentUser;

    public LoginPanel(CardLayout cardLayout, JPanel parentPanel) {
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

        loginButton = createStyledButton("Login");
        registerButton = createStyledButton("Create Account");
        skipButton = createStyledButton("Skip Account");
        skipButton.setBackground(new Color(107, 70, 193));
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

        // Login button
        gbc.gridy = 6;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        add(loginButton, gbc);

        // Register and Skip buttons
        gbc.gridy = 7;
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(new Color(26, 32, 46));
        buttonPanel.add(registerButton);
        buttonPanel.add(skipButton);
        add(buttonPanel, gbc);

        // Subtitle
        gbc.gridy = 8;
        add(createSubtitlePanel(), gbc);
    }

    private JPanel createLogoPanel() {
        JPanel logoPanel = new JPanel();
        logoPanel.setBackground(new Color(26, 32, 46));
        logoPanel.setLayout(new BorderLayout());

        JLabel logo = new JLabel("🆔", SwingConstants.CENTER);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 64));
        logo.setForeground(new Color(79, 172, 254));
        logoPanel.add(logo, BorderLayout.CENTER);

        return logoPanel;
    }

    private JPanel createTitlePanel() {
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(26, 32, 46));

        JLabel title = new JLabel("ID Card Generator", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Secure login to generate your ID card", SwingConstants.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitle.setForeground(new Color(160, 174, 192));

        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(10));
        titlePanel.add(subtitle);

        return titlePanel;
    }

    private JPanel createSubtitlePanel() {
        JPanel subtitlePanel = new JPanel();
        subtitlePanel.setBackground(new Color(26, 32, 46));

        JLabel subtitle = new JLabel("💡 Skip account to generate ID cards without saving login details");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setForeground(new Color(114, 135, 150));
        subtitlePanel.add(subtitle);

        return subtitlePanel;
    }

    private void setupListeners() {
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                login();
            }
        });

        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(parentPanel, "register");
            }
        });

        skipButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                skipAccount();
            }
        });
    }

    private void login() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            showMessage("Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            DatabaseManager db = DatabaseManager.getInstance();
            User user = db.authenticateUser(username, password);

            if (user != null) {
                currentUser = user;
                showMessage("Login successful!", "Success", JOptionPane.INFORMATION_MESSAGE);

                // Pass the current user to the form panel
                for (Component comp : parentPanel.getComponents()) {
                    if (comp instanceof FormPanel) {
                        ((FormPanel) comp).setCurrentUser(currentUser);
                        break;
                    }
                }

                cardLayout.show(parentPanel, "form");
                clearFields();
            } else {
                showMessage("Invalid username or password", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            showMessage("Database error occurred", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void skipAccount() {
        currentUser = new User("guest", true);
        showMessage("You can now create ID cards without an account. Cards won't be saved permanently.", "Skip Mode",
                JOptionPane.INFORMATION_MESSAGE);

        // Pass the current user to the form panel
        for (Component comp : parentPanel.getComponents()) {
            if (comp instanceof FormPanel) {
                ((FormPanel) comp).setCurrentUser(currentUser);
                break;
            }
        }

        cardLayout.show(parentPanel, "form");
    }

    private void clearFields() {
        usernameField.setText("");
        passwordField.setText("");
    }

    private void showMessage(String message, String title, int messageType) {
        JOptionPane.showMessageDialog(this, message, title, messageType);
    }

    public User getCurrentUser() {
        return currentUser;
    }
}
