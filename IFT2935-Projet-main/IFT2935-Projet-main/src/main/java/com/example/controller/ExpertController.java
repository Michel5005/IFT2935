package com.example.controller;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.dao.EstimationDAO;
import com.example.dao.ProduitDAO;
import com.example.model.Estimation;
import com.example.model.Produit;
import com.example.model.StatutEstimation;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class ExpertController {
    @FXML
    private TableView<Produit> tableProduits;
    @FXML
    private TextField champMontant;
    @FXML
    private TableColumn<Produit, Integer> colId;
    @FXML
    private TableColumn<Produit, String> colNom;
    @FXML
    private TableColumn<Produit, String> colSpec;
    @FXML
    private TableColumn<Produit, BigDecimal> colPrix;

    private final ProduitDAO produitDAO = new ProduitDAO();
    private final EstimationDAO estimationDAO = new EstimationDAO();

    private int idExpert;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("idProd"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colSpec.setCellValueFactory(new PropertyValueFactory<>("spec"));
        colPrix.setCellValueFactory(new PropertyValueFactory<>("prixSouhaite"));
    }

    public void setExpert(int idExpert) {
        this.idExpert = idExpert;
        loadProduitsSansEstimation();
    }

    private void loadProduitsSansEstimation() {
        tableProduits.getItems().setAll(produitDAO.getProduitsSansEstimation());
    }

    @FXML
    private void giveEstimation() {
        Produit p = tableProduits.getSelectionModel().getSelectedItem();

        if (p == null)
            return;

        BigDecimal montant = new BigDecimal(champMontant.getText());

        Estimation e = new Estimation(
                montant,
                StatutEstimation.EN_ATTENTE,
                LocalDate.now(),
                p.getIdProd(),
                idExpert);

        estimationDAO.insert(e);
        loadProduitsSansEstimation();
    }
}
