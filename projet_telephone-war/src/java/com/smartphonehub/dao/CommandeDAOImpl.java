package com.smartphonehub.dao;

import com.smartphonehub.model.Commande;
import com.smartphonehub.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CommandeDAOImpl implements CommandeDAO {
    private Connection connection;

    private void checkConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DBConnection.getConnection();
        }
    }

    @Override
    public void placerCommande(Commande commande) throws SQLException {
        // Schema verified: article_id, client_id, total, date_commande
        String sql = "INSERT INTO commandes (article_id, client_id, total, date_commande) VALUES (?, ?, ?, NOW())";
        checkConnection();
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, commande.getArticleId());
            pstmt.setInt(2, commande.getUtilisateurId());
            pstmt.setDouble(3, commande.getMontantPaye());
            pstmt.executeUpdate();
        }
    }

    @Override
    public List<Commande> listerCommandesParUtilisateur(int utilisateurId) {
        List<Commande> commandes = new ArrayList<>();
        // Using simple select first to ensure fields are correct
        String sql = "SELECT * FROM commandes WHERE client_id = ? ORDER BY date_commande DESC";
        try {
            checkConnection();
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setInt(1, utilisateurId);
                try (ResultSet rs = pstmt.executeQuery()) {
                    while (rs.next()) {
                        Commande c = new Commande();
                        c.setId(rs.getInt("id"));
                        // Retrieve using correct column names
                        c.setArticleId(rs.getInt("article_id"));
                        c.setUtilisateurId(rs.getInt("client_id"));
                        c.setMontantPaye(rs.getDouble("total"));
                        c.setDateCommande(rs.getTimestamp("date_commande"));

                        // Optional: Fetch article name slightly less efficiently but safely for now
                        // or leave null. Let's leave null to avoid complex JOIN debugging for this
                        // step.
                        commandes.add(c);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return commandes;
    }

    @Override
    public int compterTotalCommandes() {
        String sql = "SELECT COUNT(*) FROM commandes";
        try {
            checkConnection();
            try (Statement stmt = connection.createStatement();
                    ResultSet rs = stmt.executeQuery(sql)) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}
