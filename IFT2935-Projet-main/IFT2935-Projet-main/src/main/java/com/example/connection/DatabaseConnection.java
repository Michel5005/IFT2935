package com.example.connection;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConnection {

    private static Connection connection = null;

    private static Properties loadProperties() throws IOException {
        Properties props = new Properties();
        InputStream input = DatabaseConnection.class
            .getClassLoader()
            .getResourceAsStream("db.properties");

        if (input == null) {
            throw new IOException("db.properties file not found");
        }

        props.load(input);
        return props;
    }

    public static Connection getConnection() throws SQLException {
        try {
            if (connection == null || connection.isClosed()) {
                Properties props = loadProperties();
                connection = DriverManager.getConnection(
                    props.getProperty("db.url"),
                    props.getProperty("db.user"),
                    props.getProperty("db.password")
                );
                System.out.println("Connected to database successfully!");
            }
        } catch (IOException e) {
            throw new SQLException("Failed to load db.properties: " + e.getMessage());
        }
        return connection;
    }

    public static void closeConnection() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
            System.out.println("Connection closed.");
        }
    }
}