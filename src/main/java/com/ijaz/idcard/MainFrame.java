package com.ijaz.idcard;

import com.ijaz.idcard.ui.*;
import com.ijaz.idcard.model.User;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private LoginPanel loginPanel;
    private RegisterPanel registerPanel;
    private FormPanel formPanel;
    private CardPanel cardPanel;

    public MainFrame() {
        initializeComponents();
        setupLayout();
        setupFrame();
    }

    private void initializeComponents() {
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        cardPanel = new CardPanel(cardLayout, mainPanel);
        formPanel = new FormPanel(cardLayout, mainPanel, cardPanel);
        loginPanel = new LoginPanel(cardLayout, mainPanel);
        registerPanel = new RegisterPanel(cardLayout, mainPanel);

        mainPanel.add(loginPanel, "login");
        mainPanel.add(registerPanel, "register");
        mainPanel.add(formPanel, "form");
        mainPanel.add(cardPanel, "card");
    }

    private void setupLayout() {
        setLayout(new BorderLayout());
        add(mainPanel, BorderLayout.CENTER);
    }

    private void setupFrame() {
        setTitle("ID Card Generator System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setResizable(true);

        // Set application icon
        try {
            setIconImage(Toolkit.getDefaultToolkit().createImage(""));
        } catch (Exception e) {
            // Icon not found, continue without it
        }
    }

    public void setCurrentUser(User user) {
        formPanel.setCurrentUser(user);
    }

    public CardPanel getCardPanel() {
        return cardPanel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
            } catch (Exception e) {
                // Fallback to default
                e.printStackTrace();
            }

            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
