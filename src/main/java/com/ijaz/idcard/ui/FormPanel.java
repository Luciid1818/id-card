package com.ijaz.idcard.ui;

import com.ijaz.idcard.database.DatabaseManager;
import com.ijaz.idcard.model.IDCard;
import com.ijaz.idcard.model.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class FormPanel extends JPanel {
    private JTextField fullNameField;
    private JTextField collegeNameField;
    private JTextField departmentField;
    private JTextField contactNumberField;
    private JTextField joiningDateField;
    private JTextField leavingDateField;
    private JButton generateButton;
    private JButton logoutButton;
    private JButton uploadPhotoButton;
    private JLabel photoPreviewLabel;
    private CardLayout cardLayout;
    private JPanel parentPanel;
    private CardPanel cardPanel;
    private User currentUser;
    private byte[] photoData;

    public FormPanel(CardLayout cardLayout, JPanel parentPanel, CardPanel cardPanel) {
        this.cardLayout = cardLayout;
        this.parentPanel = parentPanel;
        this.cardPanel = cardPanel;
        initializeComponents();
        setupLayout();
        setupListeners();
    }

    private void initializeComponents() {
        setBackground(new Color(26, 32, 46));

        fullNameField = createStyledTextField();
        collegeNameField = createStyledTextField();
        departmentField = createStyledTextField();
        contactNumberField = createStyledTextField();
        joiningDateField = createStyledTextField();
        leavingDateField = createStyledTextField();

        generateButton = createStyledButton("Generate ID Card");
        logoutButton = createStyledButton("Logout");
        logoutButton.setBackground(new Color(108, 117, 125));
        logoutButton.setPreferredSize(new Dimension(100, 35));

        uploadPhotoButton = createStyledButton("Upload Photo");
        uploadPhotoButton.setBackground(new Color(16, 185, 129));

        photoPreviewLabel = new JLabel("📷", SwingConstants.CENTER);
        photoPreviewLabel.setPreferredSize(new Dimension(150, 150));
        photoPreviewLabel.setBorder(BorderFactory.createLineBorder(new Color(79, 172, 254), 3));
        photoPreviewLabel.setOpaque(true);
        photoPreviewLabel.setBackground(new Color(45, 55, 72));
        photoPreviewLabel.setFont(new Font("Segoe UI", Font.BOLD, 48));
        photoPreviewLabel.setForeground(new Color(160, 174, 192));
    }

    private JTextField createStyledTextField() {
        JTextField field = new JTextField(20);
        field.setBackground(new Color(45, 55, 72));
        field.setForeground(new Color(224, 230, 237));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(74, 85, 104), 2),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        return field;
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
        setLayout(new BorderLayout());

        // Logout button at top right
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(26, 32, 46));
        topPanel.add(logoutButton, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // Main content
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(26, 32, 46));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // Title
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(createTitlePanel(), gbc);

        // Skip mode indicator
        gbc.gridy = 1;
        mainPanel.add(createSkipModePanel(), gbc);

        // Form fields
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;

        // Full Name
        mainPanel.add(new JLabel("Full Name:"), gbc);
        gbc.gridy = 3;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        mainPanel.add(fullNameField, gbc);

        // College Name
        gbc.gridy = 4;
        gbc.fill = GridBagConstraints.NONE;
        mainPanel.add(new JLabel("College Name:"), gbc);
        gbc.gridy = 5;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        mainPanel.add(collegeNameField, gbc);

        // Department
        gbc.gridy = 6;
        gbc.fill = GridBagConstraints.NONE;
        mainPanel.add(new JLabel("Department:"), gbc);
        gbc.gridy = 7;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        mainPanel.add(departmentField, gbc);

        // Dates row
        gbc.gridy = 8;
        gbc.fill = GridBagConstraints.NONE;
        JPanel datesPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        datesPanel.setBackground(new Color(26, 32, 46));

        JPanel joiningPanel = new JPanel(new BorderLayout());
        joiningPanel.setBackground(new Color(26, 32, 46));
        joiningPanel.add(new JLabel("Joining Date:"), BorderLayout.NORTH);
        joiningPanel.add(joiningDateField, BorderLayout.CENTER);
        datesPanel.add(joiningPanel);

        JPanel leavingPanel = new JPanel(new BorderLayout());
        leavingPanel.setBackground(new Color(26, 32, 46));
        leavingPanel.add(new JLabel("Leaving Date:"), BorderLayout.NORTH);
        leavingPanel.add(leavingDateField, BorderLayout.CENTER);
        datesPanel.add(leavingPanel);

        mainPanel.add(datesPanel, gbc);

        // Contact Number
        gbc.gridy = 9;
        mainPanel.add(new JLabel("Contact Number:"), gbc);
        gbc.gridy = 10;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        mainPanel.add(contactNumberField, gbc);

        // Photo upload
        gbc.gridy = 11;
        gbc.fill = GridBagConstraints.NONE;
        mainPanel.add(new JLabel("Photo Upload:"), gbc);
        gbc.gridy = 12;
        JPanel photoPanel = new JPanel(new BorderLayout());
        photoPanel.setBackground(new Color(26, 32, 46));
        photoPanel.add(photoPreviewLabel, BorderLayout.CENTER);
        photoPanel.add(uploadPhotoButton, BorderLayout.SOUTH);
        mainPanel.add(photoPanel, gbc);

        // Generate button
        gbc.gridy = 13;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(generateButton, gbc);

        add(new JScrollPane(mainPanel), BorderLayout.CENTER);
    }

    private JPanel createTitlePanel() {
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(26, 32, 46));

        JLabel title = new JLabel("ID Card Details", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Fill in your information to generate your ID card", SwingConstants.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitle.setForeground(new Color(160, 174, 192));

        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(10));
        titlePanel.add(subtitle);

        return titlePanel;
    }

    private JPanel createSkipModePanel() {
        JPanel skipPanel = new JPanel();
        skipPanel.setBackground(new Color(26, 32, 46));
        skipPanel.setVisible(false); // Will be shown when in skip mode
        skipPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(107, 70, 193), 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));

        JLabel skipLabel = new JLabel(
                "🎯 Skip Mode Active - Your ID card will be generated instantly without saving to your account");
        skipLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        skipLabel.setForeground(new Color(196, 181, 253));
        skipPanel.add(skipLabel);

        return skipPanel;
    }

    private void setupListeners() {
        generateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                generateIDCard();
            }
        });

        logoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                logout();
            }
        });

        uploadPhotoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                uploadPhoto();
            }
        });
    }

    private void generateIDCard() {
        if (!validateForm()) {
            return;
        }

        if (currentUser == null) {
            showMessage("Please login first to generate ID card", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            IDCard card = new IDCard();
            card.setId(String.valueOf(System.currentTimeMillis()));
            card.setUsername(currentUser.getUsername());
            card.setFullName(fullNameField.getText().trim());
            card.setCollegeName(collegeNameField.getText().trim());
            card.setDepartment(departmentField.getText().trim());
            card.setJoiningDate(LocalDate.parse(joiningDateField.getText().trim()));
            card.setLeavingDate(LocalDate.parse(leavingDateField.getText().trim()));
            card.setContactNumber(contactNumberField.getText().trim());
            card.setPhotoData(photoData);
            card.setCreatedAt(LocalDateTime.now());

            // Handle skip mode
            if (currentUser.isSkipMode()) {
                // Display card directly without saving
                displayIDCard(card);
                cardLayout.show(parentPanel, "card");
                clearForm();
            } else {
                // Save to database
                DatabaseManager db = DatabaseManager.getInstance();
                if (db.saveIDCard(card)) {
                    displayIDCard(card);
                    cardLayout.show(parentPanel, "card");
                    clearForm();
                } else {
                    showMessage("Failed to save ID card", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            showMessage("Error generating ID card", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean validateForm() {
        if (fullNameField.getText().trim().isEmpty() ||
                collegeNameField.getText().trim().isEmpty() ||
                departmentField.getText().trim().isEmpty() ||
                joiningDateField.getText().trim().isEmpty() ||
                leavingDateField.getText().trim().isEmpty() ||
                contactNumberField.getText().trim().isEmpty()) {
            showMessage("Please fill in all required fields", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        try {
            LocalDate joiningDate = LocalDate.parse(joiningDateField.getText().trim());
            LocalDate leavingDate = LocalDate.parse(leavingDateField.getText().trim());

            if (leavingDate.isBefore(joiningDate)) {
                showMessage("Leaving date cannot be before joining date", "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (Exception e) {
            showMessage("Please enter valid dates in YYYY-MM-DD format", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    private void uploadPhoto() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
                "Image files", "jpg", "jpeg", "png", "gif"));

        if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();

            if (selectedFile.length() > 5 * 1024 * 1024) { // 5MB limit
                showMessage("Photo size must be less than 5MB", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                photoData = Files.readAllBytes(selectedFile.toPath());
                ImageIcon icon = new ImageIcon(photoData);
                Image img = icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
                photoPreviewLabel.setIcon(new ImageIcon(img));
                photoPreviewLabel.setText("");
            } catch (IOException ex) {
                ex.printStackTrace();
                showMessage("Error loading photo", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void logout() {
        currentUser = null;
        photoData = null;
        clearForm();
        cardLayout.show(parentPanel, "login");
    }

    private void clearForm() {
        fullNameField.setText("");
        collegeNameField.setText("");
        departmentField.setText("");
        contactNumberField.setText("");
        joiningDateField.setText("");
        leavingDateField.setText("");
        photoData = null;
        photoPreviewLabel.setIcon(null);
        photoPreviewLabel.setText("📷");
    }

    private void displayIDCard(IDCard card) {
        // Display the card using CardPanel
        cardPanel.displayCard(card);
    }

    private void showMessage(String message, String title, int messageType) {
        JOptionPane.showMessageDialog(this, message, title, messageType);
    }

    public void setCurrentUser(User user) {
        this.currentUser = user;
        // Show skip mode indicator if applicable
        if (user != null && user.isSkipMode()) {
            // Find and show the skip mode panel
            for (Component comp : getComponents()) {
                if (comp instanceof JScrollPane) {
                    JScrollPane scroll = (JScrollPane) comp;
                    JPanel mainPanel = (JPanel) scroll.getViewport().getView();
                    for (Component innerComp : mainPanel.getComponents()) {
                        if (innerComp instanceof JPanel && ((JPanel) innerComp).getComponentCount() > 0) {
                            Component firstComp = ((JPanel) innerComp).getComponent(0);
                            if (firstComp instanceof JLabel &&
                                    ((JLabel) firstComp).getText().contains("Skip Mode")) {
                                innerComp.setVisible(true);
                                break;
                            }
                        }
                    }
                    break;
                }
            }
        }
    }
}
