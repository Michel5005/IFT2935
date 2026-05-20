package com.example.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.example.connection.DatabaseConnection;
import com.example.model.Produit;

public class ProduitDAO {
    public List<Produit> getAllDisplayedProducts() {
        List<Produit> list = new ArrayList<>();

        String sql = """
                    SELECT p.id_prod, p.nom, p.spec, p.prix_souhaite
                    FROM produit p
                    ORDER BY p.id_prod
                """;

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql);
                ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                list.add(new Produit(
                        result.getInt("id_prod"),
                        result.getString("nom"),
                        result.getString("spec"),
                        result.getBigDecimal("prix_souhaite")));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public Produit getById(int id) {
        String sql = "SELECT * FROM produit WHERE id_prod = ?";

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setInt(1, id);
            ResultSet result = statement.executeQuery();

            if (result.next()) {
                return new Produit(
                        result.getInt("id_prod"),
                        result.getString("nom"),
                        result.getString("spec"),
                        result.getBigDecimal("prix_souhaite"));
            }
        } catch (SQLException e) {
            System.out.println("Erreur dans la méthode getById: " + e.getMessage());
        }

        return null;
    }

    public boolean insert(Produit p) {
        String sql = """
                        INSERT INTO produit (id_prod, spec, nom, prix_souhaite)
                        VALUES(?,?,?,?)
                """;

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setInt(1, p.getIdProd());
            statement.setString(2, p.getSpec());
            statement.setString(3, p.getNom());
            statement.setBigDecimal(4, p.getPrixSouhaite());

            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode insert: " + e.getMessage());
            return false;
        }
    }

    public boolean update(Produit p) {
        String sql = """
                        UPDATE produit
                        SET spec = ?, nom = ?, prix_souhaite = ?
                        WHERE id_prod = ?
                """;

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setString(1, p.getSpec());
            statement.setString(2, p.getNom());
            statement.setBigDecimal(3, p.getPrixSouhaite());
            statement.setInt(4, p.getIdProd());

            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode update: " + e.getMessage());
            return false;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM produit WHERE id_prod = ?";

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode delete: " + e.getMessage());
            return false;
        }
    }

    public List<Produit> getProduitsByAnnonceur(int idAnnonceur) {
        List<Produit> list = new ArrayList<>();

        String sql = """
                SELECT p.id_prod, p.nom, p.spec, p.prix_souhaite
                FROM produit p
                JOIN affiche a ON p.id_prod = a.id_prod
                WHERE a.id_ann = ?
                ORDER BY p.id_prod
                """;

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setInt(1, idAnnonceur);
            ResultSet result = statement.executeQuery();

            while (result.next()) {
                list.add(new Produit(
                        result.getInt("id_prod"),
                        result.getString("nom"),
                        result.getString("spec"),
                        result.getBigDecimal("prix_souhaite")));
            }
        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode getProduitsByAnnonceur: " + e.getMessage());
        }

        return list;
    }

    public List<Produit> getProduitsSansEstimation() {
        List<Produit> list = new ArrayList<>();

        String sql = """
                SELECT p.id_prod, p.nom, p.spec, p.prix_souhaite
                FROM produit p
                WHERE p.id_prod NOT IN (SELECT id_prod FROM estimation)
                ORDER BY p.id_prod
                """;

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql);
                ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                list.add(new Produit(
                        result.getInt("id_prod"),
                        result.getString("nom"),
                        result.getString("spec"),
                        result.getBigDecimal("prix_souhaite")));
            }
        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode getProduitsSansEstimation: " + e.getMessage());
        }

        return list;
    }
}
