package com.example.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Estimation {
    private BigDecimal montantEst;
    private StatutEstimation statutEst;
    private LocalDate dateEst;
    private int idProd;
    private int idExp;

    public Estimation() {}

    public Estimation(BigDecimal montantEst, StatutEstimation statutEst, LocalDate dateEst,
                      int idProd, int idExp) {
        this.montantEst = montantEst;
        this.statutEst = statutEst;
        this.dateEst = dateEst;
        this.idProd = idProd;
        this.idExp = idExp;
    }

    public BigDecimal getMontantEst() { return montantEst; }
    public void setMontantEst(BigDecimal montantEst) { this.montantEst = montantEst; }

    public StatutEstimation getStatutEst() { return statutEst; }
    public void setStatutEst(StatutEstimation statutEst) { this.statutEst = statutEst; }

    public LocalDate getDateEst() { return dateEst; }
    public void setDateEst(LocalDate dateEst) { this.dateEst = dateEst; }

    public int getIdProd() { return idProd; }
    public void setIdProd(int idProd) { this.idProd = idProd; }

    public int getIdExp() { return idExp; }
    public void setIdExp(int idExp) { this.idExp = idExp; }

    @Override
    public String toString() {
        return "Estimation{idProd=" + idProd + ", montant=" + montantEst + ", statut=" + statutEst + "}";
    }
}
