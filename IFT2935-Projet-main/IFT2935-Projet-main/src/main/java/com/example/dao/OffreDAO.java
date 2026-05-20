package com.example.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.example.connection.DatabaseConnection;
import com.example.model.Offre;
import com.example.model.StatutOffre;

public class OffreDAO {
    public List<Offre> getAllOffers() {
        List<Offre> list = new ArrayList<>();

        String sql = """
                SELECT o.id_offre, o.montant, o.statut, o.date_off, o.id_prod, o.id_ach, u.pseudo AS nom_acheteur
                FROM offre o
                JOIN utilisateur u ON o.id_ach = u.id_util
                ORDER BY o.id_offre
                """;

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql);
                ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                list.add(map(result));
            }
        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode getAllOffers: " + e.getMessage());
        }

        return list;
    }

    public List<Offre> getOffersByBuyer(int idAch) {
        List<Offre> list = new ArrayList<>();

        String sql = """
                SELECT o.id_offre, o.montant, o.statut, o.date_off, o.id_prod, o.id_ach, u.pseudo AS nom_acheteur, p.nom AS nom_produit
                FROM offre o
                JOIN utilisateur u ON o.id_ach = u.id_util
                JOIN produit p ON o.id_prod = p.id_prod
                WHERE o.id_ach = ?
                ORDER BY o.date_off DESC
                """;

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setInt(1, idAch);
            ResultSet result = statement.executeQuery();

            while (result.next()) {
                list.add(map(result));
            }
        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode getOffersByBuyer: " + e.getMessage());
        }

        return list;
    }

    public List<Offre> getOffersByProduct(int idProd) {
        List<Offre> list = new ArrayList<>();

        String sql = """
                SELECT o.id_offre, o.montant, o.statut, o.date_off, o.id_prod, o.id_ach, u.pseudo AS nom_acheteur, p.nom AS nom_produit
                FROM offre o
                JOIN utilisateur u ON o.id_ach = u.id_util
                JOIN produit p ON o.id_prod = p.id_prod
                WHERE o.id_prod = ?
                ORDER BY o.montant DESC
                """;

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setInt(1, idProd);
            ResultSet result = statement.executeQuery();

            while (result.next()) {
                list.add(map(result));
            }
        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode getOffersByProduct: " + e.getMessage());
        }

        return list;
    }

    public boolean updateStatus(int idOffre, StatutOffre statut) {
        String sql = """
                UPDATE offre
                SET statut = ?
                WHERE id_offre = ?
                """;

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setString(1, statut.getValeurSql());
            statement.setInt(2, idOffre);

            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode updateStatus: " + e.getMessage());
            return false;
        }
    }

    public boolean insert(Offre o) {
        String sql = """
                INSERT INTO offre (montant, statut, date_off, id_prod, id_ach)
                VALUES (?,?,?,?,?)
                """;

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setBigDecimal(1, o.getMontant());
            statement.setString(2, o.getStatut().getValeurSql());
            statement.setDate(3, Date.valueOf(o.getDateOff()));
            statement.setInt(4, o.getIdProd());
            statement.setInt(5, o.getIdAch());

            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode insert: " + e.getMessage());
            return false;
        }
    }

    public boolean delete(int idOffre) {
        String sql = "DELETE FROM offre WHERE id_offre = ?";

        try (Connection connexion = DatabaseConnection.getConnection();
                PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setInt(1, idOffre);
            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Erreur dans la méthode delete: " + e.getMessage());
            return false;
        }
    }

    private Offre map(ResultSet result) throws SQLException {
        Offre o = new Offre(
                result.getInt("id_offre"),
                result.getBigDecimal("montant"),
                StatutOffre.fromSql(result.getString("statut")),
                result.getDate("date_off").toLocalDate(),
                result.getInt("id_prod"),
                result.getInt("id_ach"));

        o.setNomAcheteur(result.getString("nom_acheteur"));

        o.setNomProduit(result.getString("nom_produit"));

        return o;
    }
}
