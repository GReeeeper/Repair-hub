package com.repairshop.dao;

import com.repairshop.model.*;
import java.sql.*;
import java.util.List;

public class ReparationDAO {
    public Utilisateur getUtilisateur(String username) {
        // JDBC query to fetch user
        try (Connection conn = DatabaseConnection.getConnection()) {
            // Implement SELECT query
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void saveDemande(DemandeReparation demande) {
        // JDBC INSERT for demande and articles
    }
    public boolean saveReparateur(Reparateur reparateur) {
        String sql = "INSERT INTO reparateur (id, nom_utilisateur, mot_de_passe, role, nom, email, numero_telephone, pourcentage_commission) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, reparateur.getId());
            stmt.setString(2, reparateur.getNomUtilisateur());
            stmt.setString(3, reparateur.getMotDePasse());
            stmt.setString(4, reparateur.getRole());
            stmt.setString(5, reparateur.getNom());
            stmt.setString(6, reparateur.getEmail());
            stmt.setString(7, reparateur.getNumeroTelephone());
            stmt.setDouble(8, reparateur.getPourcentageCommission());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
 // In ReparationDAO.java
    public DemandeReparation getDemandeByCodeSuivi(String codeSuivi) {
        String sql = "SELECT d.*, r.numero_telephone FROM demande_reparation d JOIN reparateur r ON d.reparateur_id = r.id WHERE d.code_suivi = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, codeSuivi);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                DemandeReparation demande = new DemandeReparation();
                demande.setId(rs.getInt("id"));
                demande.setStatut(rs.getString("statut"));
                demande.setDateCreation(rs.getDate("date_creation"));
                demande.setCodeSuivi(rs.getString("code_suivi"));
                // Set repairer contact
                Reparateur reparateur = new Reparateur();
                reparateur.setNumeroTelephone(rs.getString("numero_telephone"));
                demande.setReparateurAssigne(reparateur);
                return demande;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    // Add more CRUD methods
}