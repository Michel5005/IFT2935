package com.example.controller;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.dao.EstimationDAO;
import com.example.dao.OffreDAO;
import com.example.dao.ProduitDAO;
import com.example.model.Estimation;
import com.example.model.Offre;
import com.example.model.Produit;
import com.example.model.StatutEstimation;
import com.example.model.StatutOffre;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class AnnonceurController {
    @FXML
    private TableView<Produit> tableProduits;
    @FXML
    private TableView<Offre> tableOffres;
    @FXML
    private Label labelEstimation;
    @FXML
    private TableColumn<Produit, Integer> colId;
    @FXML
    private TableColumn<Produit, String> colNom;
    @FXML
    private TableColumn<Produit, String> colSpec;
    @FXML
    private TableColumn<Produit, BigDecimal> colPrix;

    @FXML
    private TableColumn<Offre, Integer> colIdOffre;
    @FXML
    private TableColumn<Offre, BigDecimal> colMontant;
    @FXML
    private TableColumn<Offre, String> colStatut;
    @FXML
    private TableColumn<Offre, LocalDate> colDate;
    @FXML
    private TableColumn<Offre, String> colAcheteur;

    private final ProduitDAO produitDAO = new ProduitDAO();
    private final OffreDAO offreDAO = new OffreDAO();
    private final EstimationDAO estimationDAO = new EstimationDAO();

    private int idAnnonceur;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("idProd"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colSpec.setCellValueFactory(new PropertyValueFactory<>("spec"));
        colPrix.setCellValueFactory(new PropertyValueFactory<>("prixSouhaite"));

        colIdOffre.setCellValueFactory(new PropertyValueFactory<>("idOffre"));
        colMontant.setCellValueFactory(new PropertyValueFactory<>("montant"));
        colStatut.setCellValueFactory(new PropertyValueFactory<>("statut"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("dateOff"));
        colAcheteur.setCellValueFactory(new PropertyValueFactory<>("nomAcheteur"));

    }

    public void setAnnonceur(int idAnnonceur) {
        this.idAnnonceur = idAnnonceur;
        loadProducts();
    }

    private void loadProducts() {
        tableProduits.getItems().setAll(produitDAO.getProduitsByAnnonceur(idAnnonceur));
    }

    @FXML
    private void selectedProduct() {
        Produit p = tableProduits.getSelectionModel().getSelectedItem();

        if (p == null)
            return;

        loadOffers(p.getIdProd());
        loadEstimation(p.getIdProd());
    }

    private void loadOffers(int idProd) {
        tableOffres.getItems().setAll(offreDAO.getOffersByProduct(idProd));
    }

    private void loadEstimation(int idProd) {
        Estimation estimation = estimationDAO.getEstimationsByProduct(idProd).stream().findFirst().orElse(null);

        if (estimation == null) {
            labelEstimation.setText("Aucune Estimation");
        } else {
            labelEstimation.setText("Estimation: " + estimation.getMontantEst() + " (" + estimation.getStatutEst() + ")");
        }
    }

    @FXML
    private void acceptEstimation() {
        Produit p = tableProduits.getSelectionModel().getSelectedItem();

        if (p == null)
            return;

        estimationDAO.updateStatus(p.getIdProd(), p.getIdProd(), StatutEstimation.ACCEPTEE);
        loadEstimation(p.getIdProd());
    }

    @FXML
    private void denyEstimation() {
        Produit p = tableProduits.getSelectionModel().getSelectedItem();

        if (p == null)
            return;

        estimationDAO.updateStatus(p.getIdProd(), p.getIdProd(), StatutEstimation.REFUSEE);
        loadEstimation(p.getIdProd());
    }

    @FXML

    private void acceptOffer() {
        Offre o = tableOffres.getSelectionModel().getSelectedItem();

        if (o == null)
            return;

        offreDAO.updateStatus(o.getIdOffre(), StatutOffre.ACCEPTEE);
        loadOffers(o.getIdProd());
    }

    @FXML
    private void denyOffer() {
        Offre o = tableOffres.getSelectionModel().getSelectedItem();

        if (o == null)
            return;

        offreDAO.updateStatus(o.getIdOffre(), StatutOffre.REFUSEE);
        loadOffers(o.getIdProd());
    }
}
