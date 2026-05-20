package com.example.model;

public class Annonceur extends Utilisateur {

    public Annonceur() {}

    public Annonceur(int idUtil, String pseudo, String mdp) {
        super(idUtil, pseudo, mdp);
    }

    @Override
    public String toString() {
        return "Annonceur{idUtil=" + getIdUtil() + ", pseudo='" + getPseudo() + "'}";
    }
}
