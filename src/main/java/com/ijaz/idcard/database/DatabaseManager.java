package com.ijaz.idcard.database;

import com.ijaz.idcard.model.User;
import com.ijaz.idcard.model.IDCard;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private static DatabaseManager instance;
    private Connection connection;
    private DatabaseConfig config;

    private DatabaseManager() throws SQLException {
        config = new DatabaseConfig();
        initializeDatabase();
    }

    public static DatabaseManager getInstance() throws SQLException {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    private void initializeDatabase() throws SQLException {
        // Load the appropriate JDBC driver
        try {
            Class.forName(config.getDriver());
        } catch (ClassNotFoundException e) {
            throw new SQLException("Database driver not found: " + config.getDriver(), e);
        }

        connection = DriverManager.getConnection(config.getUrl(), config.getUsername(), config.getPassword());

        // Create users table
        String createUsersTable = """
                CREATE TABLE IF NOT EXISTS users (
                    id VARCHAR(255) PRIMARY KEY,
                    username VARCHAR(255) UNIQUE NOT NULL,
                    password VARCHAR(255) NOT NULL,
                    created_at TIMESTAMP NOT NULL
                )
                """;

        // Create id_cards table
        String createIDCardsTable = """
                CREATE TABLE IF NOT EXISTS id_cards (
                    id VARCHAR(255) PRIMARY KEY,
                    username VARCHAR(255) NOT NULL,
                    full_name VARCHAR(255) NOT NULL,
                    college_name VARCHAR(255) NOT NULL,
                    department VARCHAR(255) NOT NULL,
                    joining_date DATE NOT NULL,
                    leaving_date DATE NOT NULL,
                    contact_number VARCHAR(20) NOT NULL,
                    photo_data BLOB,
                    created_at TIMESTAMP NOT NULL,
                    FOREIGN KEY (username) REFERENCES users(username) ON DELETE CASCADE
                )
                """;

        try (Statement stmt = connection.createStatement()) {
            stmt.execute(createUsersTable);
            stmt.execute(createIDCardsTable);
        }
    }

    public boolean createUser(User user) {
        String sql = "INSERT INTO users (id, username, password, created_at) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, user.getId());
            pstmt.setString(2, user.getUsername());
            pstmt.setString(3, user.getPassword());
            pstmt.setTimestamp(4, Timestamp.valueOf(user.getCreatedAt()));
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public User authenticateUser(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new User(
                        rs.getString("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getTimestamp("created_at").toLocalDateTime());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean userExists(String username) {
        String sql = "SELECT COUNT(*) FROM users WHERE username = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            return rs.next() && rs.getInt(1) > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean saveIDCard(IDCard card) {
        String sql = "INSERT INTO id_cards (id, username, full_name, college_name, department, joining_date, leaving_date, contact_number, photo_data, created_at) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, card.getId());
            pstmt.setString(2, card.getUsername());
            pstmt.setString(3, card.getFullName());
            pstmt.setString(4, card.getCollegeName());
            pstmt.setString(5, card.getDepartment());
            pstmt.setDate(6, Date.valueOf(card.getJoiningDate()));
            pstmt.setDate(7, Date.valueOf(card.getLeavingDate()));
            pstmt.setString(8, card.getContactNumber());
            if (card.getPhotoData() != null) {
                pstmt.setBytes(9, card.getPhotoData());
            } else {
                pstmt.setNull(9, Types.BLOB);
            }
            pstmt.setTimestamp(10, Timestamp.valueOf(card.getCreatedAt()));
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<IDCard> getUserIDCards(String username) {
        List<IDCard> cards = new ArrayList<>();
        String sql = "SELECT * FROM id_cards WHERE username = ? ORDER BY created_at DESC";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                IDCard card = new IDCard();
                card.setId(rs.getString("id"));
                card.setUsername(rs.getString("username"));
                card.setFullName(rs.getString("full_name"));
                card.setCollegeName(rs.getString("college_name"));
                card.setDepartment(rs.getString("department"));
                card.setJoiningDate(rs.getDate("joining_date").toLocalDate());
                card.setLeavingDate(rs.getDate("leaving_date").toLocalDate());
                card.setContactNumber(rs.getString("contact_number"));
                card.setPhotoData(rs.getBytes("photo_data"));
                card.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
                cards.add(card);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cards;
    }

    public void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
