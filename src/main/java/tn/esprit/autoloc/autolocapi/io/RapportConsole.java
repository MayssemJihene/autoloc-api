package tn.esprit.autoloc.autolocapi.io;

import tn.esprit.autoloc.autolocapi.domain.Agence;

public class RapportConsole implements IRapport {

    private final IRapport delegate;

    public RapportConsole(IRapport delegate) {
        this.delegate = delegate;
    }

    @Override
    public String generer(Agence agence, double total) {
        System.out.println(RapportTexte.entete(agence));
        return delegate.generer(agence, total);
    }
}