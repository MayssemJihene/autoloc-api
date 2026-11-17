package tn.esprit.autoloc.autolocapi.io;

import tn.esprit.autoloc.autolocapi.domain.Agence;

public class RapportTexte implements IRapport {

    public static String entete(Agence agence) {
        return "Id: " + agence.getId() + ", Nom :" + agence.getNom();
    }

    @Override
    public String generer(Agence agence, double total) {
        return entete(agence) + "Total " + total;
    }
}