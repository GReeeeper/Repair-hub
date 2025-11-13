package com.repairshop.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Article {
    private int id;
    private String type; // e.g., "Téléphone", "PC"
    private String specifications;
    private String dommages;
    private double coutReparation;
}