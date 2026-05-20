package com.example.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Offre {
    private int idOffre;
    private BigDecimal montant;
    private StatutOffre statut;
    private LocalDate dateOff;
    private int idProd;
    private int idAch;
    private String nomAcheteur;
    private String nomProduit;

    public Offre() {}

    public Offre(int idOffre, BigDecimal montant, StatutOffre statut, LocalDate dateOff,
                 int idProd, int idAch) {
        this.idOffre = idOffre;
        this.montant = montant;
        this.statut = statut;
        this.dateOff = dateOff;
        this.idProd = idProd;
        this.idAch = idAch;
    }

    
    public String getNomProduit() { return nomProduit; }
    public void setNomProduit(String nomProduit ) { this.nomProduit = nomProduit; }

    
    public String getNomAcheteur() { return nomAcheteur; }
    public void setNomAcheteur(String nomAcheteur ) { this.nomAcheteur = nomAcheteur; }


    public int getIdOffre() { return idOffre; }
    public void setIdOffre(int idOffre) { this.idOffre = idOffre; }

    public BigDecimal getMontant() { return montant; }
    public void setMontant(BigDecimal montant) { this.montant = montant; }

    public StatutOffre getStatut() { return statut; }
    public void setStatut(StatutOffre statut) { this.statut = statut; }

    public LocalDate getDateOff() { return dateOff; }
    public void setDateOff(LocalDate dateOff) { this.dateOff = dateOff; }

    public int getIdProd() { return idProd; }
    public void setIdProd(int idProd) { this.idProd = idProd; }

    public int getIdAch() { return idAch; }
    public void setIdAch(int idAch) { this.idAch = idAch; }

    @Override
    public String toString() {
        return "Offre{idOffre=" + idOffre + ", idProd=" + idProd + ", montant=" + montant + ", statut=" + statut + "}";
    }
}
