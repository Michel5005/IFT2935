package com.example.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.LinkedHashMap;
import java.util.Map;

import com.example.connection.DatabaseConnection;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class RequetesController {

    @FXML
    private TextField productIdField;

    @FXML
    private TableView<ObservableList<String>> resultTable;

    @FXML
    private Label statusLabel;

    private final Map<String, String> queries = createQueries();

    @FXML
    private void initialize() {
        productIdField.setText("1");
        resultTable.setColumnResizePolicy(TableView.UNCONSTRAINED_RESIZE_POLICY);
        statusLabel.setText("Saisissez un identifiant puis choisissez une requête.");
    }

    @FXML
    private void runQuery1() {
        runQuery(queries.get("1"), null);
    }

    @FXML
    private void runQuery2() {
        String sql = queries.get("2");
        Integer idProd;
        try {
            idProd = Integer.valueOf(productIdField.getText().trim());
        } catch (NumberFormatException e) {
            statusLabel.setText("Identifiant de produit invalide.");
            return;
        }
        runQuery(sql, idProd);
    }

    @FXML
    private void runQuery3() {
        runQuery(queries.get("3"), null);
    }

    @FXML
    private void runQuery4() {
        runQuery(queries.get("4"), null);
    }

    @FXML
    private void runQuery5() {
        runQuery(queries.get("5"), null);
    }

    @FXML
    private void runQuery6() {
        runQuery(queries.get("6"), null);
    }

    @FXML
    private void runQuery7() {
        runQuery(queries.get("7"), null);
    }

    @FXML
    private void runQuery8() {
        runQuery(queries.get("8"), null);
    }

    @FXML
    private void runQuery9() {
        runQuery(queries.get("9"), null);
    }

    @FXML
    private void runQuery10() {
        runQuery(queries.get("10"), null);
    }

    private void runQuery(String sql, Integer paramId) {
        resultTable.getColumns().clear();
        resultTable.getItems().clear();
        statusLabel.setText("");

        if (sql == null) {
            statusLabel.setText("Requête invalide.");
            return;
        }

        try {
            Connection conn = DatabaseConnection.getConnection();
            if (paramId != null) {
                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setInt(1, paramId);
                    try (ResultSet rs = stmt.executeQuery()) {
                        populateTable(rs);
                    }
                }
            } else {
                try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
                    populateTable(rs);
                }
            }
        } catch (Exception e) {
            statusLabel.setText("Erreur SQL: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void populateTable(ResultSet rs) throws SQLException {
        ResultSetMetaData meta = rs.getMetaData();
        int columnCount = meta.getColumnCount();

        for (int i = 1; i <= columnCount; i++) {
            TableColumn<ObservableList<String>, String> column = new TableColumn<>(meta.getColumnLabel(i));
            final int columnIndex = i - 1;
            column.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().get(columnIndex)));
            column.setMinWidth(80);
            column.setPrefWidth(i == 1 ? 130 : 170);
            resultTable.getColumns().add(column);
        }

        int rowCount = 0;
        while (rs.next()) {
            ObservableList<String> row = FXCollections.observableArrayList();
            for (int i = 1; i <= columnCount; i++) {
                row.add(rs.getString(i));
            }
            resultTable.getItems().add(row);
            rowCount++;
        }

        if (rowCount == 0) {
            statusLabel.setText("Aucun résultat.");
        } else {
            statusLabel.setText(rowCount + " ligne(s) affichée(s).");
        }
    }

    private Map<String, String> createQueries() {
        Map<String, String> map = new LinkedHashMap<>();

        map.put("1", "SELECT p.id_prod, p.nom, p.spec, p.prix_souhaite, a.date_aff " +
                "FROM produit p JOIN affiche a ON p.id_prod = a.id_prod " +
                "ORDER BY a.date_aff DESC;");

        map.put("2", "SELECT o.id_offre, o.montant, o.statut, o.date_off " +
                "FROM offre o " +
                "WHERE o.id_prod = ? " +
                "ORDER BY o.date_off DESC;");

        map.put("3", "SELECT c.nom_cat, p.id_prod, p.nom, p.prix_souhaite " +
                "FROM categorie c " +
                "JOIN appartient_a ap ON c.id_cat = ap.id_cat " +
                "JOIN produit p ON ap.id_prod = p.id_prod " +
                "ORDER BY c.nom_cat, p.nom;");

        map.put("4", "SELECT est.id_exp, est.id_prod, est.montant_est, est.statut_est, est.date_est " +
                "FROM estimation est " +
                "JOIN expert e ON est.id_exp = e.id_util " +
                "ORDER BY est.date_est DESC;");

        map.put("5", "SELECT p.id_prod, p.nom, AVG(o.montant) AS moyenne_offres " +
                "FROM produit p " +
                "JOIN offre o ON p.id_prod = o.id_prod " +
                "GROUP BY p.id_prod, p.nom " +
                "ORDER BY moyenne_offres DESC;");

        map.put("6", "SELECT u.pseudo AS annonceur, p.nom AS produit, p.prix_souhaite, est.montant_est, est.statut_est, a.date_aff " +
                "FROM affiche a " +
                "JOIN produit p ON a.id_prod = p.id_prod " +
                "JOIN annonceur ann ON a.id_ann = ann.id_util " +
                "JOIN utilisateur u ON ann.id_util = u.id_util " +
                "JOIN estimation est ON p.id_prod = est.id_prod " +
                "WHERE est.statut_est = 'acceptee' " +
                "ORDER BY a.date_aff DESC;");

        map.put("7", "SELECT o.id_offre, u.pseudo AS acheteur, p.nom AS produit, o.montant, o.statut, o.date_off " +
                "FROM offre o " +
                "JOIN acheteur ach ON o.id_ach = ach.id_util " +
                "JOIN utilisateur u ON ach.id_util = u.id_util " +
                "JOIN produit p ON o.id_prod = p.id_prod " +
                "ORDER BY o.date_off DESC;");

        map.put("8", "SELECT p.nom AS produit, c.nom_cat AS categorie, u.pseudo AS annonceur, a.date_aff " +
                "FROM produit p " +
                "JOIN appartient_a ap ON p.id_prod = ap.id_prod " +
                "JOIN categorie c ON ap.id_cat = c.id_cat " +
                "JOIN affiche a ON p.id_prod = a.id_prod " +
                "JOIN annonceur ann ON a.id_ann = ann.id_util " +
                "JOIN utilisateur u ON ann.id_util = u.id_util " +
                "ORDER BY c.nom_cat, p.nom;");

        map.put("9", "SELECT u.pseudo AS acheteur, p.nom AS produit, o.montant AS offre, est.montant_est AS estimation " +
                "FROM offre o " +
                "JOIN acheteur ach ON o.id_ach = ach.id_util " +
                "JOIN utilisateur u ON ach.id_util = u.id_util " +
                "JOIN produit p ON o.id_prod = p.id_prod " +
                "JOIN estimation est ON p.id_prod = est.id_prod " +
                "WHERE est.statut_est = 'acceptee' AND o.montant >= est.montant_est " +
                "ORDER BY o.montant DESC;");

        map.put("10", "SELECT p.id_prod, p.nom AS produit, u.pseudo AS annonceur, COUNT(o.id_offre) AS nb_offres, MAX(o.montant) AS meilleure_offre " +
                "FROM produit p " +
                "JOIN affiche a ON p.id_prod = a.id_prod " +
                "JOIN annonceur ann ON a.id_ann = ann.id_util " +
                "JOIN utilisateur u ON ann.id_util = u.id_util " +
                "LEFT JOIN offre o ON p.id_prod = o.id_prod " +
                "GROUP BY p.id_prod, p.nom, u.pseudo " +
                "ORDER BY nb_offres DESC, meilleure_offre DESC NULLS LAST;");

        return map;
    }
}
