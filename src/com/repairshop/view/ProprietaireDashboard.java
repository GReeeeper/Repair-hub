package com.repairshop.view;

import com.repairshop.controller.ReparationController;
import com.repairshop.model.Reparateur;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ProprietaireDashboard extends JFrame {
    private ReparationController controller;

    public ProprietaireDashboard(ReparationController controller) {
        this.controller = controller;

        setTitle("RepairHub - Tableau de Bord Propriétaire");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        // Add Repair Guy Button
        JButton addRepairButton = new JButton("Ajouter un Réparateur");
        addRepairButton.setBackground(new Color(76, 175, 80));
        addRepairButton.setForeground(Color.WHITE);
        addRepairButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Open add form
                new AddReparateurFrame(controller);
            }
        });

        add(addRepairButton, BorderLayout.CENTER);
        setVisible(true);
    }
}

class AddReparateurFrame extends JFrame {
    public AddReparateurFrame(ReparationController controller) {
        setTitle("Ajouter un Réparateur");
        setSize(400, 300);
        setLayout(new GridLayout(7, 2));

        JTextField idField = new JTextField();
        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        JTextField nomField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField commissionField = new JTextField();

        add(new JLabel("ID:"));
        add(idField);
        add(new JLabel("Nom d'utilisateur:"));
        add(usernameField);
        add(new JLabel("Mot de passe:"));
        add(passwordField);
        add(new JLabel("Nom:"));
        add(nomField);
        add(new JLabel("Email:"));
        add(emailField);
        add(new JLabel("Téléphone:"));
        add(phoneField);
        add(new JLabel("Commission (%):"));
        add(commissionField);

        JButton saveButton = new JButton("Sauvegarder");
        saveButton.addActionListener(e -> {
            try {
                Reparateur reparateur = new Reparateur(
                    Integer.parseInt(idField.getText()),
                    usernameField.getText(),
                    new String(passwordField.getPassword()),
                    "Réparateur",
                    nomField.getText(),
                    emailField.getText(),
                    Double.parseDouble(commissionField.getText()),
                    phoneField.getText()
                );
                if (controller.ajouterReparateur(reparateur)) {
                    JOptionPane.showMessageDialog(null, "Réparateur ajouté!");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(null, "Erreur.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Entrées invalides.");
            }
        });
        add(saveButton);

        setVisible(true);
    }
}