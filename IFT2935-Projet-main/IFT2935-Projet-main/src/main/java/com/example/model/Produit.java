package com.example.model;

import java.math.BigDecimal;

public class Produit {
    private int idProd;
    private String spec;
    private String nom;
    private BigDecimal prixSouhaite;

    public Produit() {}

    public Produit(int idProd, String spec, String nom, BigDecimal prixSouhaite) {
        this.idProd = idProd;
        this.spec = spec;
        this.nom = nom;
        this.prixSouhaite = prixSouhaite;
    }

    public int getIdProd() { return idProd; }
    public void setIdProd(int idProd) { this.idProd = idProd; }

    public String getSpec() { return spec; }
    public void setSpec(String spec) { this.spec = spec; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public BigDecimal getPrixSouhaite() { return prixSouhaite; }
    public void setPrixSouhaite(BigDecimal prixSouhaite) { this.prixSouhaite = prixSouhaite; }

    @Override
    public String toString() {
        return "Produit{idProd=" + idProd + ", nom='" + nom + "', prixSouhaite=" + prixSouhaite + "}";
    }
}
