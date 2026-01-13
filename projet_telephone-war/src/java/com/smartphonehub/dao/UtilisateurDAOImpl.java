package com.smartphonehub.dao;

import com.smartphonehub.model.Utilisateur;
import com.smartphonehub.util.DBConnection;
import java.sql.*;

/**
 * Implémentation JDBC de UtilisateurDAO.
 */
public class UtilisateurDAOImpl implements UtilisateurDAO {
    private Connection connection;

    public UtilisateurDAOImpl() {
        this.connection = DBConnection.getConnection();
    }

    private void checkConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DBConnection.getConnection();
        }
    }

    @Override
    public Utilisateur authentifier(String nom, String motDePasse) {
        String sql = "SELECT * FROM utilisateurs WHERE nom = ? AND mot_de_passe = ?";
        try {
            checkConnection();
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setString(1, nom);
                pstmt.setString(2, motDePasse);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        return mapResultSetToUtilisateur(rs);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Utilisateur trouverParNom(String nom) {
        String sql = "SELECT * FROM utilisateurs WHERE nom = ?";
        try {
            checkConnection();
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setString(1, nom);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        return mapResultSetToUtilisateur(rs);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    private Utilisateur mapResultSetToUtilisateur(ResultSet rs) throws SQLException {
        return new Utilisateur(
                rs.getInt("id"),
                rs.getString("nom"),
                rs.getString("email"),
                rs.getString("mot_de_passe"),
                rs.getString("role"),
                rs.getString("nom_complet"),
                rs.getString("telephone"),
                rs.getString("adresse"),
                rs.getTimestamp("date_creation"),
                rs.getTimestamp("derniere_connexion"),
                rs.getBoolean("actif"));
    }

    @Override
    public int inscrire(Utilisateur utilisateur) {
        String sql = "INSERT INTO utilisateurs (nom, email, mot_de_passe, role, nom_complet, telephone, adresse, actif) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            checkConnection();
            try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                pstmt.setString(1, utilisateur.getNom());
                pstmt.setString(2, utilisateur.getEmail());
                pstmt.setString(3, utilisateur.getMotDePasse());
                pstmt.setString(4, utilisateur.getRole());
                pstmt.setString(5, utilisateur.getNomComplet());
                pstmt.setString(6, utilisateur.getTelephone());
                pstmt.setString(7, utilisateur.getAdresse());
                pstmt.setBoolean(8, true); // Par défaut actif
                pstmt.executeUpdate();

                try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        return generatedKeys.getInt(1);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    @Override
    public void mettreAJourDerniereConnexion(int userId) {
        String sql = "UPDATE utilisateurs SET derniere_connexion = CURRENT_TIMESTAMP WHERE id = ?";
        try {
            checkConnection();
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setInt(1, userId);
                pstmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean existeParEmail(String email) {
        String sql = "SELECT 1 FROM utilisateurs WHERE email = ?";
        try {
            checkConnection();
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setString(1, email);
                try (ResultSet rs = pstmt.executeQuery()) {
                    return rs.next();
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean existeParNom(String nom) {
        String sql = "SELECT 1 FROM utilisateurs WHERE nom = ?";
        try {
            checkConnection();
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setString(1, nom);
                try (ResultSet rs = pstmt.executeQuery()) {
                    return rs.next();
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean existeParMotDePasse(String password) {
        String sql = "SELECT 1 FROM utilisateurs WHERE mot_de_passe = ?";
        try {
            checkConnection();
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setString(1, password);
                try (ResultSet rs = pstmt.executeQuery()) {
                    return rs.next();
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public void mettreAJour(Utilisateur utilisateur) {
        String sql = "UPDATE utilisateurs SET nom = ?, email = ?, mot_de_passe = ?, nom_complet = ?, telephone = ?, adresse = ? WHERE id = ?";
        try {
            checkConnection();
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setString(1, utilisateur.getNom());
                pstmt.setString(2, utilisateur.getEmail());
                pstmt.setString(3, utilisateur.getMotDePasse());
                pstmt.setString(4, utilisateur.getNomComplet());
                pstmt.setString(5, utilisateur.getTelephone());
                pstmt.setString(6, utilisateur.getAdresse());
                pstmt.setInt(7, utilisateur.getId());
                pstmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
