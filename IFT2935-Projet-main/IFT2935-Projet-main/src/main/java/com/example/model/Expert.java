package com.example.model;

public class Expert extends Utilisateur {

    public Expert() {}

    public Expert(int idUtil, String pseudo, String mdp) {
        super(idUtil, pseudo, mdp);
    }

    @Override
    public String toString() {
        return "Expert{idUtil=" + getIdUtil() + ", pseudo='" + getPseudo() + "'}";
    }
}
