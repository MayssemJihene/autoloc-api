package tn.esprit.autoloc.autolocapi.io;

import org.springframework.stereotype.Component;

@Component
public class RapportFactory {

    public IRapport create(boolean console) {
        IRapport rapport = new RapportTexte();
        return console ? new RapportConsole(rapport) : rapport;
    }
}