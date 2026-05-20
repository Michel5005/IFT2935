package com.example.model;

public enum StatutOffre {
    EN_ATTENTE("en_attente"),
    ACCEPTEE("acceptee"),
    REFUSEE("refusee"),
    CONCLUE("conclue");

    private final String valeurSql;

    StatutOffre(String valeurSql) {
        this.valeurSql = valeurSql;
    }

    public String getValeurSql() { return valeurSql; }

    public static StatutOffre fromSql(String valeur) {
        for (StatutOffre s : values()) {
            if (s.valeurSql.equals(valeur)) return s;
        }
        throw new IllegalArgumentException("Statut offre inconnu : " + valeur);
    }
}
