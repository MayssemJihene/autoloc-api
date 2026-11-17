package tn.esprit.autoloc.autolocapi.io;

import tn.esprit.autoloc.autolocapi.domain.Agence;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class RapportConsole implements IRapport {

    private final IRapport delegate;

    public RapportConsole(IRapport delegate) {
        this.delegate = delegate;
    }

    public String generer(Agence agence, double total) {
        log.info(RapportTexte.entete(agence));
        return delegate.generer(agence, total);
    }
}