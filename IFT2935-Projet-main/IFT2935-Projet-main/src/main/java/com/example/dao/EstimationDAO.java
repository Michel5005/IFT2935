package com.example.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.example.connection.DatabaseConnection;
import com.example.model.Estimation;
import com.example.model.StatutEstimation;

public class EstimationDAO {
    public List<Estimation> getAllEstimations() {
        List<Estimation> list = new ArrayList<>();

        String sql = """
                SELECT montant_est, statut_est, date_est, id_prod, id_exp
                FROM estimation
                ORDER BY date_est DESC
                """;

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql);
                ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                list.add(map(result));
            }
        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode getAllEstimations: " + e.getMessage());
        }

        return list;
    }

    public List<Estimation> getEstimationByExpert(int idExp) {
        List<Estimation> list = new ArrayList<>();

        String sql = """
                SELECT montant_est, statut_est, date_est, id_prod, id_exp
                FROM estimation
                WHERE id_exp = ?
                ORDER BY date_est DESC
                """;

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setInt(1, idExp);
            ResultSet result = statement.executeQuery();

            while (result.next()) {
                list.add(map(result));
            }
        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode getEstimationByExpert: " + e.getMessage());
        }

        return list;
    }

    public List<Estimation> getEstimationsByProduct(int idProd) {
        List<Estimation> list = new ArrayList<>();

        String sql = """
                SELECT montant_est, statut_est, date_est, id_prod, id_exp
                FROM estimation
                WHERE id_prod = ?
                ORDER BY date_est DESC
                """;

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setInt(1, idProd);
            ResultSet result = statement.executeQuery();

            while (result.next()) {
                list.add(map(result));
            }

        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode getEstimationByProduct: " + e.getMessage());
        }

        return list;
    }

    public boolean updateStatus(int idProd, int idExp, StatutEstimation statut) {
        String sql = """
                UPDATE estimation
                SET statut_est = ?
                WHERE id_prod = ? AND id_exp = ?
                """;

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setString(1, statut.getValeurSql());
            statement.setInt(2, idProd);
            statement.setInt(3, idExp);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode updateStatus: " + e.getMessage());
            return false;
        }
    }

    public boolean insert(Estimation e) {
        String sql = """
                INSERT INTO estimation (montant_est, statut_est, date_est, id_prod, id_exp)
                VALUES (?,?,?,?,?)
                """;

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setBigDecimal(1, e.getMontantEst());
            statement.setString(2, e.getStatutEst().getValeurSql());
            statement.setDate(3, Date.valueOf(e.getDateEst()));
            statement.setInt(4, e.getIdProd());
            statement.setInt(5, e.getIdExp());

            return statement.executeUpdate() > 0;

        } catch (SQLException exception) {
            System.err.println("Erreur dans la méthode insert: " + exception.getMessage());
            return false;
        }
    }

    public boolean delete(int idProd, int idExp) {
        String sql = "DELETE FROM estimation WHERE id_prod = ? AND id_exp = ?";

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setInt(1, idProd);
            statement.setInt(2, idExp);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode delete: " + e.getMessage());
            return false;
        }
    }

    private Estimation map(ResultSet result) throws SQLException {
        return new Estimation(
                result.getBigDecimal("montant_est"),
                StatutEstimation.fromSql(result.getString("statut_est")),
                result.getDate("date_est").toLocalDate(),
                result.getInt("id_prod"),
                result.getInt("id_exp"));
    }
}
