package com.repairshop.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Utilisateur {
    private int id;
    private String nomUtilisateur;
    private String motDePasse;
    private String role; // e.g., "Propriétaire", "Réparateur"

    public boolean sAuthentifier(String inputPassword) {
        return this.motDePasse.equals(inputPassword);
    }
}