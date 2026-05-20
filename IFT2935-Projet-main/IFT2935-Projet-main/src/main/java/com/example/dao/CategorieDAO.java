package com.example.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.example.connection.DatabaseConnection;
import com.example.model.Categorie;

public class CategorieDAO {
    public List<Categorie> getAll() {

        List<Categorie> list = new ArrayList<>();

        String sql = "SELECT id_cat, nom_cat, description FROM categorie ORDER BY nom_cat";

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql);
                ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                list.add(map(result));
            }
        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode getAll: " + e.getMessage());
        }

        return list;
    }

    public Categorie getById(int idCat) {
        String sql = "SELECT id_cat, nom_cat, description FROM utilisateur WHERE id_cat = ?";

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setInt(1, idCat);
            ResultSet result = statement.executeQuery();

            if (result.next()) {
                return map(result);
            }
        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode getById: " + e.getMessage());
        }

        return null;
    }

    public boolean insert(Categorie c) {
        String sql = "INSERT INTO categorie (nom_cat, description) VALUES (?, ?)";

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setString(1, c.getNomCat());
            statement.setString(2, c.getDescription());

            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode insert: " + e.getMessage());
            return false;
        }
    }

    public boolean delete(int idCat) {
        String sql = "DELETE FROM categorie WHERE id_cat = ?";

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setInt(1, idCat);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode delete: " + e.getMessage());
            return false;
        }
    }

    private Categorie map(ResultSet result) throws SQLException {
        return new Categorie(
                result.getInt("id_cat"),
                result.getString("nom_cat"),
                result.getString("description"));
    }

    public boolean updateCategorie(Categorie c) {
        String sql = """
                UPDATE categorie
                SET nom_cat = ?, description = ?
                WHERE id_cat = ?
                """;

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setString(1, c.getNomCat());
            statement.setString(2, c.getDescription());
            statement.setInt(3, c.getIdCat());

            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode updateCategorie: " + e.getMessage());
            return false;
        }
    }

    public List<Categorie> getCategoriesByProduct(int idProd) {
        List<Categorie> list = new ArrayList<>();

        String sql = """
                SELECT c.id_cat, c.nom_cat, c.description
                FROM categorie c
                JOIN appartient_a a ON c.id_cat = a.id_cat
                WHERE a.id_prod = ?
                ORDER BY c.nom_cat
                """;

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setInt(1, idProd);
            ResultSet result = statement.executeQuery();

            while (result.next()) {
                list.add(map(result));
            }
        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode getCategoriesByProduct: " + e.getMessage());
        }

        return list;
    }

    public boolean addCategorieToProduct(int idProd, int idCat) {
        String sql = "INSERT INTO appartient_a (id_prod, id_cat) VALUES (?, ?)";

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setInt(1, idProd);
            statement.setInt(2, idCat);

            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode addCategorieToProduct: " + e.getMessage());
            return false;
        }
    }

    public boolean removeCategorieFromProduct(int idProd, int idCat) {
        String sql = "DELETE FROM appartient_a WHERE id_prod = ? AND id_cat = ?";

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setInt(1, idProd);
            statement.setInt(2, idCat);

            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode removeCategorieFromProduct: " + e.getMessage());
            return false;
        }
    }
}
