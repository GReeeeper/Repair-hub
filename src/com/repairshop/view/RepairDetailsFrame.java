package com.repairshop.view;

import com.repairshop.model.DemandeReparation;

import javax.swing.*;
import java.awt.*;

public class RepairDetailsFrame extends JFrame {
    public RepairDetailsFrame(DemandeReparation demande) {
        setTitle("RepairHub - Détails de Réparation");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        // Details Panel
        JPanel detailsPanel = new JPanel();
        detailsPanel.setBackground(Color.WHITE);
        detailsPanel.setLayout(new BoxLayout(detailsPanel, BoxLayout.Y_AXIS));

        detailsPanel.add(new JLabel("Statut: " + demande.getStatut()));
        detailsPanel.add(new JLabel("Prix Total: " + demande.calculerCoutTotal() + " €"));
        detailsPanel.add(new JLabel("Contact Réparateur: " + (demande.getReparateurAssigne() != null ? demande.getReparateurAssigne().getNumeroTelephone() : "N/A")));

        JButton backButton = new JButton("Retour");
        backButton.setBackground(new Color(76, 175, 80));
        backButton.setForeground(Color.WHITE);
        backButton.addActionListener(e -> {
            new ClientTrackingFrame(null); // Go back (pass controller if needed)
            dispose();
        });
        detailsPanel.add(backButton);

        add(detailsPanel, BorderLayout.CENTER);
        setVisible(true);
    }
}