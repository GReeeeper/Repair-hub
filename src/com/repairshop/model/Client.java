package com.repairshop.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Client {
    private int id;
    private String nom;
    private String numeroTelephone;
    private String codeSuivi;

    public void payer(double montant) {
        // Logic to process payment (integrate with Caisse)
    }
}