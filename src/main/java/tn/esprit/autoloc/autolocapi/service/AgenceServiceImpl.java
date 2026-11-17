package tn.esprit.autoloc.autolocapi.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.autolocapi.Utils;
import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;

import java.util.ArrayList;
import java.util.List;

@Primary
@Service
public class AgenceServiceImpl extends GenericServiceImpl<Agence, Long>
        implements IAgenceService, IAgenceSimulation {

    private final VehiculeServiceImpl vehiculeServiceImpl;
    private final IEmployeService employeService;

    public AgenceServiceImpl(IAgenceRepository repository,
                             VehiculeServiceImpl vehiculeServiceImpl,
                             IEmployeService employeService) {
        super(repository);
        this.vehiculeServiceImpl = vehiculeServiceImpl;
        this.employeService = employeService;
    }

    @Override
    public boolean check(Agence agence, boolean isNew) {
        return agence != null
                && Utils.isNotEmpty(agence.getNom())
                && Utils.isNotEmpty(agence.getVille());
    }

    @Override
    public boolean hasVehicules(Long id) {
        return !findById(id).getVehicules().isEmpty();
    }

    @Override
    protected String getEntityName() { return "Agence"; }

    @Override
    protected Long getId(Agence agence) { return agence.getId(); }

    @Override
    protected void setFields(Agence source, Agence target) {
        target.setNom(source.getNom());
        target.setVille(source.getVille());
        target.setAdresse(source.getAdresse());
        target.setTelephone(source.getTelephone());
    }

    @Override
    @Transactional
    public Agence updateAvecEmployes(Long id, Agence agence) {
        Agence updated = update(id, agence);
        List<Employe> inserted = new ArrayList<>();
        for (Employe e : agence.getEmployes()) {
            updated.addEmploye(e);
            inserted.add(employeService.create(e));
        }
        updated.setEffectif(inserted.size());
        return repository.save(updated);
    }

    @Override
    public String simuler(Agence agence, int nbJours, VehiculeOffre offre) {
        StringBuilder rapport = new StringBuilder();
        rapport.append("Id: " + agence.getId() + ", Nom :" + agence.getNom() + "Tel : " + agence.getTelephone() + "\n");
        double total = 0;
        for (Vehicule vehicule : agence.getVehicules()) {
            total += vehiculeServiceImpl.calculTarif(vehicule, nbJours, offre);
        }
        rapport.append(" Total " + total);
        return rapport.toString();
    }
}