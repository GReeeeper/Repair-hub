package com.repairshop.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;
import java.util.stream.Collectors;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Caisse {
    private int id;
    private String type; // "Globale" or "Individuelle"
    private double montantTotal;
    private List<String> logs; // List of transaction logs

    public void ajouterTransaction(String log) {
        logs.add(log);
        // Update montantTotal using streams for efficiency
        montantTotal = logs.stream()
                .mapToDouble(l -> Double.parseDouble(l.split(" ")[1])) // Parse amount
                .sum();
    }

    // Monthly reset: Filter and sum logs for the month (simplified)
    public void reinitialiserMensuelle() {
        // Logic to reset based on date; for now, clear logs
        logs.clear();
        montantTotal = 0;
    }

    // Filter logs using streams
    public List<String> filtrerLogsParType(String type) {
        return logs.stream()
                .filter(log -> log.contains(type))
                .collect(Collectors.toList());
    }
}