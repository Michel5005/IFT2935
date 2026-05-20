package com.example.model;

public class Acheteur extends Utilisateur {

    public Acheteur() {}

    public Acheteur(int idUtil, String pseudo, String mdp) {
        super(idUtil, pseudo, mdp);
    }

    @Override
    public String toString() {
        return "Acheteur{idUtil=" + getIdUtil() + ", pseudo='" + getPseudo() + "'}";
    }
}
