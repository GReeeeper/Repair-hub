package com.repairshop.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Proprietaire extends Reparateur {
    private Caisse caisseGlobale; // Global cash register

    public Proprietaire(int id, String nomUtilisateur, String motDePasse, String role, String nom, String email, double pourcentageCommission, String numeroTelephone) {
        super(id, nomUtilisateur, motDePasse, role, nom, email, pourcentageCommission, numeroTelephone);
        this.caisseGlobale = new Caisse();
    }

    // Method to view all individual caisses (logic in controller)
    public void consulterTousOnglets() {
        // Implementation in controller
    }
}