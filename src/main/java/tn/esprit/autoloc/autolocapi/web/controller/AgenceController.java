package tn.esprit.autoloc.autolocapi.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.service.IAgenceService;
import tn.esprit.autoloc.autolocapi.service.IAgenceSimulation;

import java.util.List;

@RestController
@RequestMapping("agences")
@RequiredArgsConstructor
public class AgenceController {
    private final IAgenceSimulation simulation;

    private final IAgenceService agenceService;

    @GetMapping
    public List<Agence> findAll() {
        return agenceService.findAll();
    }

    @GetMapping("{id}")
    public Agence findById(@PathVariable Long id) {
        return agenceService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Agence create(@RequestBody Agence agence) {// NOSONAR
        return agenceService.create(agence);
    } // NOSONAR

    @PutMapping("{id}")
    public Agence update(@PathVariable Long id, @RequestBody Agence agence) {// NOSONAR
        return agenceService.update(id, agence);
    }// NOSONAR

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        agenceService.deleteById(id);
    }
    @GetMapping("{id}/simulation")
    public String simuler(@PathVariable Long id,
                          @RequestParam int jours,
                          @RequestParam VehiculeOffre offre) {
        return simulation.simuler(agenceService.findById(id), jours, offre);
    }
    @PutMapping("{id}/employes")
    public Agence updateAvecEmployes(@PathVariable Long id, @RequestBody Agence agence) {// NOSONAR
        return agenceService.updateAvecEmployes(id, agence);
    }
}