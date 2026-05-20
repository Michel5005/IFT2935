package com.example.model;

public class Categorie {
    private int idCat;
    private String nomCat;
    private String description;

    public Categorie() {}

    public Categorie(int idCat, String nomCat, String description) {
        this.idCat = idCat;
        this.nomCat = nomCat;
        this.description = description;
    }

    public int getIdCat() { return idCat; }
    public void setIdCat(int idCat) { this.idCat = idCat; }

    public String getNomCat() { return nomCat; }
    public void setNomCat(String nomCat) { this.nomCat = nomCat; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return "Categorie{idCat=" + idCat + ", nomCat='" + nomCat + "'}";
    }
}
