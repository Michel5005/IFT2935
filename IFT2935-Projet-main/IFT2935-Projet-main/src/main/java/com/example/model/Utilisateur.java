package com.example.model;

public class Utilisateur {
    private int idUtil;
    private String pseudo;
    private String mdp;

    public Utilisateur() {}

    public Utilisateur(int idUtil, String pseudo, String mdp) {
        this.idUtil = idUtil;
        this.pseudo = pseudo;
        this.mdp = mdp;
    }

    public int getIdUtil() { return idUtil; }
    public void setIdUtil(int idUtil) { this.idUtil = idUtil; }

    public String getPseudo() { return pseudo; }
    public void setPseudo(String pseudo) { this.pseudo = pseudo; }

    public String getMdp() { return mdp; }
    public void setMdp(String mdp) { this.mdp = mdp; }

    @Override
    public String toString() {
        return "Utilisateur{idUtil=" + idUtil + ", pseudo='" + pseudo + "'}";
    }
}
