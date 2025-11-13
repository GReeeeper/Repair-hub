package com.repairshop.controller;

import com.repairshop.model.*;
import com.repairshop.dao.ReparationDAO;
import java.util.List;

public class ReparationController {
    private ReparationDAO dao = new ReparationDAO();

    public boolean authentifierUtilisateur(String username, String password) {
        // Fetch from DB and check
        return dao.getUtilisateur(username).sAuthentifier(password);
    }

    public void ajouterDemande(Reparateur reparateur, DemandeReparation demande) {
        dao.saveDemande(demande);
        reparateur.getCaisseIndividuelle().ajouterTransaction("Ajout réparation: " + demande.calculerCoutTotal());
    }
    
    // Add more methods as needed
    public DemandeReparation getDemandeByCodeSuivi(String codeSuivi) {
        return dao.getDemandeByCodeSuivi(codeSuivi);
    }
 // Add repair guy (for owner)
    public boolean ajouterReparateur(Reparateur reparateur) {
        return dao.saveReparateur(reparateur);
    }
    
}