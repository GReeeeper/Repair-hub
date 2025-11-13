package com.repairshop.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor  // Added for no-arg constructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Reparateur extends Utilisateur {
    private String nom;
    private String email;
    protected String numeroTelephone;
    private double pourcentageCommission;
    private Caisse caisseIndividuelle; // Associated individual cash register

    // Constructor using Lombok's @AllArgsConstructor from parent
    public Reparateur(int id, String nomUtilisateur, String motDePasse, String role, String nom, String email, double pourcentageCommission, String numeroTelephone) {
        super(id, nomUtilisateur, motDePasse, role);
        this.nom = nom;
        this.email = email;
        this.numeroTelephone = numeroTelephone;
        this.pourcentageCommission = pourcentageCommission;
        this.caisseIndividuelle = new Caisse(); // Initialize
    }

    // Optimized method using streams to calculate commission based on repairs
    public double calculerCommission() {
        return caisseIndividuelle.getLogs().stream()
                .mapToDouble(log -> Double.parseDouble(log.split(" ")[1])) // Assume log format: "Transaction amount"
                .sum() * pourcentageCommission / 100;
    }
}