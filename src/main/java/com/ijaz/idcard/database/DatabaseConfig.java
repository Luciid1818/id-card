package com.ijaz.idcard.database;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class DatabaseConfig {
    private static final String CONFIG_FILE = "database.properties";

    private String dbType;
    private String url;
    private String username;
    private String password;
    private String driver;

    public DatabaseConfig() {
        loadConfig();
    }

    private void loadConfig() {
        Properties props = new Properties();

        try (FileInputStream fis = new FileInputStream(CONFIG_FILE)) {
            props.load(fis);
        } catch (IOException e) {
            // Use default H2 configuration if config file not found
            setDefaultConfig();
            return;
        }

        dbType = props.getProperty("db.type", "h2");
        url = props.getProperty("db.url");
        username = props.getProperty("db.username", "sa");
        password = props.getProperty("db.password", "");

        if ("mysql".equalsIgnoreCase(dbType)) {
            driver = "com.mysql.cj.jdbc.Driver";
            if (url == null) {
                url = "jdbc:mysql://localhost:3306/id_card_db?useSSL=false&serverTimezone=UTC";
            }
        } else {
            // Default to H2
            driver = "org.h2.Driver";
            if (url == null) {
                url = "jdbc:h2:~/idcard_db;DB_CLOSE_DELAY=-1";
            }
        }
    }

    private void setDefaultConfig() {
        dbType = "h2";
        driver = "org.h2.Driver";
        url = "jdbc:h2:~/idcard_db;DB_CLOSE_DELAY=-1";
        username = "sa";
        password = "";
    }

    public String getDbType() {
        return dbType;
    }

    public String getUrl() {
        return url;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getDriver() {
        return driver;
    }
}
