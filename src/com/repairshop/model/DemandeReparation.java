package com.repairshop.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DemandeReparation {
    private int id;
    private String statut; // e.g., "En cours", "Réparé"
    private Date dateCreation;
    private Date dateCompletion;
    private byte[] imageClient; // For CCTV image
    private Client client;
    private List<Article> articles; // Multiple articles per request
    private String codeSuivi; // Added: Unique tracking code for the request
    private Reparateur reparateurAssigne;
    
    public String genererCodeSuivi() {
        this.codeSuivi = UUID.randomUUID().toString();
        return codeSuivi;
    }

    // Optimized: Use streams to calculate total cost, with null safety
    public double calculerCoutTotal() {
        if (articles == null || articles.isEmpty()) {
            return 0.0;
        }
        return articles.stream().mapToDouble(Article::getCoutReparation).sum();
    }
}