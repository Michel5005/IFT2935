package com.example.model;

import java.time.LocalDate;

public class Affiche {
    private LocalDate dateAff;
    private int idProd;
    private int idAnn;

    public Affiche() {}

    public Affiche(LocalDate dateAff, int idProd, int idAnn) {
        this.dateAff = dateAff;
        this.idProd = idProd;
        this.idAnn = idAnn;
    }

    public LocalDate getDateAff() { return dateAff; }
    public void setDateAff(LocalDate dateAff) { this.dateAff = dateAff; }

    public int getIdProd() { return idProd; }
    public void setIdProd(int idProd) { this.idProd = idProd; }

    public int getIdAnn() { return idAnn; }
    public void setIdAnn(int idAnn) { this.idAnn = idAnn; }

    @Override
    public String toString() {
        return "Affiche{idProd=" + idProd + ", idAnn=" + idAnn + ", dateAff=" + dateAff + "}";
    }
}
