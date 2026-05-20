package com.example.model;

public enum StatutEstimation {
    EN_ATTENTE("en_attente"),
    ACCEPTEE("acceptee"),
    REFUSEE("refusee");

    private final String valeurSql;

    StatutEstimation(String valeurSql) {
        this.valeurSql = valeurSql;
    }

    public String getValeurSql() { return valeurSql; }

    public static StatutEstimation fromSql(String valeur) {
        for (StatutEstimation s : values()) {
            if (s.valeurSql.equals(valeur)) return s;
        }
        throw new IllegalArgumentException("Statut estimation inconnu : " + valeur);
    }
}
