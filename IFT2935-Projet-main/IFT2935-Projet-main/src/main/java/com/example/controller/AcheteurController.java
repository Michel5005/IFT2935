package com.example.controller;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.dao.OffreDAO;
import com.example.dao.ProduitDAO;
import com.example.model.Offre;
import com.example.model.Produit;
import com.example.model.StatutOffre;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class AcheteurController {
    @FXML
    private TableView<Produit> tableProduits;
    @FXML
    private TableView<Offre> tableOffres;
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

    @FXML
    private TableColumn<Offre, Integer> colIdOffre;
    @FXML
    private TableColumn<Offre, BigDecimal> colMontant;
    @FXML
    private TableColumn<Offre, String> colStatut;
    @FXML
    private TableColumn<Offre, LocalDate> colDate;
    @FXML
    private TableColumn<Offre, String> colProduit;

    private final ProduitDAO produitDAO = new ProduitDAO();
    private final OffreDAO offreDAO = new OffreDAO();

    private int idAcheteur;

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
        colProduit.setCellValueFactory(new PropertyValueFactory<>("nomProduit"));
    }

    public void setAcheteur(int idAcheteur) {
        this.idAcheteur = idAcheteur;
        loadProducts();
        loadOffers();
    }

    private void loadProducts() {
        tableProduits.getItems().setAll(produitDAO.getAllDisplayedProducts());
    }

    private void loadOffers() {
        tableOffres.getItems().setAll(offreDAO.getOffersByBuyer(idAcheteur));
    }

    @FXML
    private void makeOffer() {
        Produit p = tableProduits.getSelectionModel().getSelectedItem();

        if (p == null)
            return;

        BigDecimal montant = new BigDecimal(champMontant.getText());

        Offre o = new Offre(0, montant, StatutOffre.EN_ATTENTE, LocalDate.now(), p.getIdProd(), idAcheteur);

        offreDAO.insert(o);

        loadOffers();
    }
}
