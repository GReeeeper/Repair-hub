package com.repairshop.view;

import com.repairshop.controller.ReparationController;
import com.repairshop.model.Reparateur;
import com.repairshop.model.Proprietaire;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainLoginFrame extends JFrame {
    private ReparationController controller = new ReparationController();

    public MainLoginFrame() {
        // Frame setup (same as before)
        setTitle("RepairHub - Connexion");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        // Logo Panel (same as before)
        JPanel logoPanel = new JPanel();
        logoPanel.setBackground(Color.WHITE);
        logoPanel.setLayout(new BoxLayout(logoPanel, BoxLayout.Y_AXIS));
        JLabel logoLabel = new JLabel("🔧 [RepairHub Logo]");
        logoLabel.setFont(new Font("Arial", Font.BOLD, 24));
        logoLabel.setForeground(new Color(76, 175, 80));
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel appNameLabel = new JLabel("RepairHub");
        appNameLabel.setFont(new Font("Arial", Font.BOLD, 32));
        appNameLabel.setForeground(new Color(76, 175, 80));
        appNameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoPanel.add(Box.createVerticalStrut(20));
        logoPanel.add(logoLabel);
        logoPanel.add(Box.createVerticalStrut(10));
        logoPanel.add(appNameLabel);
        logoPanel.add(Box.createVerticalStrut(20));

        // Login Panel (updated: removed Client from dropdown, added Client Tracking button)
        JPanel loginPanel = new JPanel(new GridBagLayout());
        loginPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        gbc.gridx = 0; gbc.gridy = 0;
        loginPanel.add(new JLabel("Rôle:"), gbc);
        gbc.gridx = 1;
        JComboBox<String> roleCombo = new JComboBox<>(new String[]{"Réparateur", "Propriétaire"});  // Removed "Client"
        roleCombo.setBackground(Color.WHITE);
        loginPanel.add(roleCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        loginPanel.add(new JLabel("Nom d'utilisateur:"), gbc);
        gbc.gridx = 1;
        JTextField usernameField = new JTextField(20);
        usernameField.setBackground(Color.WHITE);
        loginPanel.add(usernameField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        loginPanel.add(new JLabel("Mot de passe:"), gbc);
        gbc.gridx = 1;
        JPasswordField passwordField = new JPasswordField(20);
        passwordField.setBackground(Color.WHITE);
        loginPanel.add(passwordField, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        JButton loginButton = new JButton("Se Connecter");
        loginButton.setBackground(new Color(76, 175, 80));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginPanel.add(loginButton, gbc);

        // New: Client Tracking Button (direct access)
        gbc.gridy = 4;
        JButton clientTrackingButton = new JButton("Suivi Client (Sans Connexion)");
        clientTrackingButton.setBackground(new Color(76, 175, 80));
        clientTrackingButton.setForeground(Color.WHITE);
        clientTrackingButton.setFocusPainted(false);
        loginPanel.add(clientTrackingButton, gbc);

        // Error Label
        gbc.gridy = 5;
        JLabel errorLabel = new JLabel("");
        errorLabel.setForeground(Color.RED);
        loginPanel.add(errorLabel, gbc);

        // Add panels
        add(logoPanel, BorderLayout.NORTH);
        add(loginPanel, BorderLayout.CENTER);

        // Login Button Listener (same as before, without Client)
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String role = (String) roleCombo.getSelectedItem();
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());

                if (username.isEmpty() || password.isEmpty()) {
                    errorLabel.setText("Veuillez remplir tous les champs.");
                    return;
                }

                boolean authenticated = controller.authentifierUtilisateur(username, password);
                if (authenticated) {
                    if ("Propriétaire".equals(role)) {
                        new ProprietaireDashboard(controller);
                    } else if ("Réparateur".equals(role)) {
                        JOptionPane.showMessageDialog(null, "Bienvenue, Réparateur!");
                        // TODO: Open ReparateurDashboard
                    }
                    dispose();
                } else {
                    errorLabel.setText("Identifiants incorrects.");
                }
            }
        });

        // Client Tracking Button Listener (direct to tracking)
        clientTrackingButton.addActionListener(e -> {
            new ClientTrackingFrame(controller);
            dispose();
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainLoginFrame::new);
    }
}