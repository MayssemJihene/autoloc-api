package tn.esprit.autoloc.autolocapi.io;

import tn.esprit.autoloc.autolocapi.domain.Agence;

public interface IRapport {
    String generer(Agence agence, double total);
}