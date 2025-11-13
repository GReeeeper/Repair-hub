package com.repairshop.view;

import com.repairshop.controller.ReparationController;
import com.repairshop.model.DemandeReparation;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ClientTrackingFrame extends JFrame {
    private ReparationController controller;

    public ClientTrackingFrame(ReparationController controller) {
        this.controller = controller;

        // Frame setup (similar to before)
        setTitle("RepairHub - Suivi Client");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        // Title
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(Color.WHITE);
        JLabel titleLabel = new JLabel("Entrez votre Code de Suivi");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(new Color(76, 175, 80));
        titlePanel.add(titleLabel);

        // Input Panel
        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.setBackground(Color.WHITE);
        JTextField codeField = new JTextField(20);
        JButton checkButton = new JButton("Vérifier");
        checkButton.setBackground(new Color(76, 175, 80));
        checkButton.setForeground(Color.WHITE);
        inputPanel.add(new JLabel("Code de Suivi:"));
        inputPanel.add(codeField);
        inputPanel.add(checkButton);

        // Error Label
        JLabel errorLabel = new JLabel("");
        errorLabel.setForeground(Color.RED);
        inputPanel.add(errorLabel);

        add(titlePanel, BorderLayout.NORTH);
        add(inputPanel, BorderLayout.CENTER);

        // Event Listener
        checkButton.addActionListener(e -> {
            String code = codeField.getText().trim();
            if (code.isEmpty()) {
                errorLabel.setText("Entrez un code.");
                return;
            }
            DemandeReparation demande = controller.getDemandeByCodeSuivi(code);
            if (demande != null) {
                new RepairDetailsFrame(demande); // Open details page
                dispose();
            } else {
                errorLabel.setText("Code invalide.");
            }
        });

        setVisible(true);
    }
}