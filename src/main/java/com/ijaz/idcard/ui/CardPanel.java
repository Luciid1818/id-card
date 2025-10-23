package com.ijaz.idcard.ui;

import com.ijaz.idcard.model.IDCard;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.time.format.DateTimeFormatter;

public class CardPanel extends JPanel {
    private JPanel idCardPanel;
    private JButton createAnotherButton;
    private JButton downloadButton;
    private JButton logoutButton;
    private CardLayout cardLayout;
    private JPanel parentPanel;
    private IDCard currentCard;

    public CardPanel(CardLayout cardLayout, JPanel parentPanel) {
        this.cardLayout = cardLayout;
        this.parentPanel = parentPanel;
        initializeComponents();
        setupLayout();
        setupListeners();
    }

    private void initializeComponents() {
        setBackground(new Color(26, 32, 46));

        createAnotherButton = createStyledButton("Create Another Card");
        downloadButton = createStyledButton("Download Card");
        logoutButton = createStyledButton("Logout");
        logoutButton.setBackground(new Color(108, 117, 125));
        logoutButton.setPreferredSize(new Dimension(100, 35));

        idCardPanel = createIDCardPanel();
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

    private JPanel createIDCardPanel() {
        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(350, 220));
        card.setBackground(new Color(45, 55, 72));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(79, 172, 254), 2),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)));

        card.setLayout(new BorderLayout());

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(45, 55, 72));

        JLabel collegeLabel = new JLabel("University College", SwingConstants.CENTER);
        collegeLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        collegeLabel.setForeground(Color.WHITE);
        collegeLabel.setName("collegeLabel");

        JLabel subtitleLabel = new JLabel("Student ID Card", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitleLabel.setForeground(new Color(160, 174, 192));

        headerPanel.add(collegeLabel, BorderLayout.CENTER);
        headerPanel.add(subtitleLabel, BorderLayout.SOUTH);
        headerPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(255, 255, 255, 48)));

        card.add(headerPanel, BorderLayout.NORTH);

        // Content
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(new Color(45, 55, 72));

        // Photo placeholder
        JLabel photoLabel = new JLabel("👤", SwingConstants.CENTER);
        photoLabel.setPreferredSize(new Dimension(80, 80));
        photoLabel.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255, 32), 1));
        photoLabel.setOpaque(true);
        photoLabel.setBackground(new Color(255, 255, 255, 32));
        photoLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        photoLabel.setName("photoLabel");

        // Details
        JPanel detailsPanel = new JPanel();
        detailsPanel.setBackground(new Color(45, 55, 72));
        detailsPanel.setLayout(new BoxLayout(detailsPanel, BoxLayout.Y_AXIS));

        Font detailFont = new Font("Segoe UI", Font.PLAIN, 11);
        Color textColor = Color.WHITE;

        JLabel nameLabel = new JLabel("Name: -");
        nameLabel.setFont(detailFont);
        nameLabel.setForeground(textColor);
        nameLabel.setName("nameLabel");

        JLabel deptLabel = new JLabel("Dept: -");
        deptLabel.setFont(detailFont);
        deptLabel.setForeground(textColor);
        deptLabel.setName("deptLabel");

        JLabel joiningLabel = new JLabel("Joining: -");
        joiningLabel.setFont(detailFont);
        joiningLabel.setForeground(textColor);
        joiningLabel.setName("joiningLabel");

        JLabel leavingLabel = new JLabel("Leaving: -");
        leavingLabel.setFont(detailFont);
        leavingLabel.setForeground(textColor);
        leavingLabel.setName("leavingLabel");

        JLabel contactLabel = new JLabel("Contact: -");
        contactLabel.setFont(detailFont);
        contactLabel.setForeground(textColor);
        contactLabel.setName("contactLabel");

        detailsPanel.add(nameLabel);
        detailsPanel.add(Box.createVerticalStrut(3));
        detailsPanel.add(deptLabel);
        detailsPanel.add(Box.createVerticalStrut(3));
        detailsPanel.add(joiningLabel);
        detailsPanel.add(Box.createVerticalStrut(3));
        detailsPanel.add(leavingLabel);
        detailsPanel.add(Box.createVerticalStrut(3));
        detailsPanel.add(contactLabel);

        JPanel photoAndDetails = new JPanel(new BorderLayout());
        photoAndDetails.setBackground(new Color(45, 55, 72));
        photoAndDetails.add(photoLabel, BorderLayout.WEST);
        photoAndDetails.add(Box.createHorizontalStrut(15), BorderLayout.CENTER);
        photoAndDetails.add(detailsPanel, BorderLayout.EAST);

        contentPanel.add(photoAndDetails, BorderLayout.CENTER);

        card.add(contentPanel, BorderLayout.CENTER);

        return card;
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
        gbc.insets = new Insets(20, 20, 20, 20);

        // Title
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(createTitlePanel(), gbc);

        // ID Card
        gbc.gridy = 1;
        mainPanel.add(idCardPanel, gbc);

        // Buttons
        gbc.gridy = 2;
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(new Color(26, 32, 46));
        buttonPanel.add(createAnotherButton);
        buttonPanel.add(downloadButton);
        mainPanel.add(buttonPanel, gbc);

        add(mainPanel, BorderLayout.CENTER);
    }

    private JPanel createTitlePanel() {
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(26, 32, 46));

        JLabel title = new JLabel("Your ID Card", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Your ID card has been generated successfully", SwingConstants.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitle.setForeground(new Color(160, 174, 192));

        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(10));
        titlePanel.add(subtitle);

        return titlePanel;
    }

    private void setupListeners() {
        createAnotherButton.addActionListener(e -> {
            cardLayout.show(parentPanel, "form");
        });

        downloadButton.addActionListener(e -> {
            downloadCard();
        });

        logoutButton.addActionListener(e -> {
            cardLayout.show(parentPanel, "login");
        });
    }

    public void displayCard(IDCard card) {
        this.currentCard = card;

        // Update college name
        for (Component comp : idCardPanel.getComponents()) {
            if (comp instanceof JPanel) {
                JPanel header = (JPanel) comp;
                for (Component headerComp : header.getComponents()) {
                    if (headerComp instanceof JLabel && "collegeLabel".equals(((JLabel) headerComp).getName())) {
                        ((JLabel) headerComp).setText(card.getCollegeName());
                        break;
                    }
                }
            }
        }

        // Update details
        updateLabel("nameLabel", "Name: " + card.getFullName());
        updateLabel("deptLabel", "Dept: " + card.getDepartment());
        updateLabel("joiningLabel",
                "Joining: " + card.getJoiningDate().format(DateTimeFormatter.ofPattern("MMM dd, yyyy")));
        updateLabel("leavingLabel",
                "Leaving: " + card.getLeavingDate().format(DateTimeFormatter.ofPattern("MMM dd, yyyy")));
        updateLabel("contactLabel", "Contact: " + card.getContactNumber());

        // Update photo
        updatePhoto(card.getPhotoData());
    }

    private void updateLabel(String name, String text) {
        for (Component comp : idCardPanel.getComponents()) {
            if (comp instanceof JPanel) {
                updateLabelInPanel((JPanel) comp, name, text);
            }
        }
    }

    private void updateLabelInPanel(JPanel panel, String name, String text) {
        for (Component comp : panel.getComponents()) {
            if (comp instanceof JLabel && name.equals(((JLabel) comp).getName())) {
                ((JLabel) comp).setText(text);
            } else if (comp instanceof JPanel) {
                updateLabelInPanel((JPanel) comp, name, text);
            }
        }
    }

    private void updatePhoto(byte[] photoData) {
        for (Component comp : idCardPanel.getComponents()) {
            if (comp instanceof JPanel) {
                updatePhotoInPanel((JPanel) comp, photoData);
            }
        }
    }

    private void updatePhotoInPanel(JPanel panel, byte[] photoData) {
        for (Component comp : panel.getComponents()) {
            if (comp instanceof JLabel && "photoLabel".equals(((JLabel) comp).getName())) {
                if (photoData != null && photoData.length > 0) {
                    ImageIcon icon = new ImageIcon(photoData);
                    Image img = icon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
                    ((JLabel) comp).setIcon(new ImageIcon(img));
                    ((JLabel) comp).setText("");
                } else {
                    ((JLabel) comp).setIcon(null);
                    ((JLabel) comp).setText("👤");
                }
            } else if (comp instanceof JPanel) {
                updatePhotoInPanel((JPanel) comp, photoData);
            }
        }
    }

    private void downloadCard() {
        if (currentCard == null) {
            JOptionPane.showMessageDialog(this, "No card to download", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Create image of the card
        BufferedImage image = new BufferedImage(idCardPanel.getWidth(), idCardPanel.getHeight(),
                BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = image.createGraphics();

        // Fill background
        g2d.setColor(new Color(45, 55, 72));
        g2d.fillRect(0, 0, image.getWidth(), image.getHeight());

        // Paint the card panel
        idCardPanel.paint(g2d);
        g2d.dispose();

        // Save as PNG
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setSelectedFile(new File("id_card_" + currentCard.getFullName().replace(" ", "_") + ".png"));
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("PNG files", "png"));

        if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                File file = fileChooser.getSelectedFile();
                if (!file.getName().toLowerCase().endsWith(".png")) {
                    file = new File(file.getAbsolutePath() + ".png");
                }
                ImageIO.write(image, "png", file);
                JOptionPane.showMessageDialog(this, "Card saved successfully!", "Success",
                        JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error saving card", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
