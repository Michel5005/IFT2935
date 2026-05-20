package com.example.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.example.connection.DatabaseConnection;
import com.example.model.Utilisateur;

public class UtilisateurDAO {
    public List<Utilisateur> getAll() {

        List<Utilisateur> list = new ArrayList<>();

        String sql = "SELECT id_util, pseudo, mdp FROM utilisateur ORDER BY id_util";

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

    public Utilisateur getById(int id) {
        String sql = "SELECT id_util, pseudo, mdp FROM utilisateur WHERE id_util = ?";

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setInt(1, id);
            ResultSet result = statement.executeQuery();

            if (result.next()) {
                return map(result);
            }
        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode getById: " + e.getMessage());
        }

        return null;
    }

    public Utilisateur getByUsername(String pseudo) {
        String sql = " SELECT id_util, pseudo, mdp FROM utilisateur WHERE pseudo = ?";

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setString(1, pseudo);
            ResultSet result = statement.executeQuery();

            if (result.next()) {
                return map(result);
            }
        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode getByUsername: " + e.getMessage());
        }

        return null;
    }

    public Utilisateur login(String pseudo, String mdp) {
        String sql = """
                SELECT id_util, pseudo, mdp
                FROM utilisateur
                WHERE pseudo = ? AND mdp = ?
                """;

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setString(1, pseudo);
            statement.setString(2, mdp);
            ResultSet result = statement.executeQuery();

            if (result.next()) {
                return map(result);
            }
        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode login: " + e.getMessage());
        }

        return null;
    }

    public boolean insert(Utilisateur u) {
        String sql = "INSERT INTO utilisateur (pseudo, mdp) VALUES (?, ?)";

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setString(1, u.getPseudo());
            statement.setString(2, u.getMdp());

            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode insert: " + e.getMessage());
            return false;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM utilisateur WHERE id_util = ?";

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setInt(1, id);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode delete: " + e.getMessage());
            return false;
        }
    }

    public String getRole(int idUtil) {
        String sqlAnnonceur = "SELECT id_util FROM annonceur WHERE id_util = ?";
        String sqlAcheteur = "SELECT id_util FROM acheteur WHERE id_util = ?";
        String sqlExpert = "SELECT id_util FROM expert WHERE id_util = ?";

        try (Connection connexion = DatabaseConnection.getConnection()) {
            try (PreparedStatement statement = connexion.prepareStatement(sqlAnnonceur)) {
                statement.setInt(1, idUtil);

                if (statement.executeQuery().next())
                    return "annonceur";
            }

            try (PreparedStatement statement = connexion.prepareStatement(sqlAcheteur)) {
                statement.setInt(1, idUtil);

                if (statement.executeQuery().next())
                    return "acheteur";
            }

            try (PreparedStatement statement = connexion.prepareStatement(sqlExpert)) {
                statement.setInt(1, idUtil);

                if (statement.executeQuery().next())
                    return "expert";
            }
        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode getRole: " + e.getMessage());
        }

        return "Non trouvé";
    }

    private Utilisateur map(ResultSet result) throws SQLException {
        return new Utilisateur(
                result.getInt("id_util"),
                result.getString("pseudo"),
                result.getString("mdp"));
    }
}