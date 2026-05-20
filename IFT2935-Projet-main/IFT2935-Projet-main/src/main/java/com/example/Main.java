package com.example;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.example.connection.DatabaseConnection;

public class Main {
    public static void main(String[] args) {
        try {
            Connection conn = DatabaseConnection.getConnection();

            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery(
                "SELECT id_prod, nom, prix_souhaite FROM produit LIMIT 10"
            );

            while (rs.next()) {
                int id = rs.getInt("id_prod");
                String nom = rs.getString("nom");
                double prix = rs.getDouble("prix_souhaite");

                System.out.println(id + " | " + nom + " | " + prix);
            }

            rs.close();
            stmt.close();
            DatabaseConnection.closeConnection();

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}