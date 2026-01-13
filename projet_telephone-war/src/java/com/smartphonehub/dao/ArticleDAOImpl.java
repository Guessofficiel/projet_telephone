package com.smartphonehub.dao;

import com.smartphonehub.model.Article;
import com.smartphonehub.model.Telephone;
import com.smartphonehub.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implémentation JDBC pour l'interface ArticleDAO.
 */
public class ArticleDAOImpl implements ArticleDAO {
    private Connection connection;

    private void checkConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DBConnection.getConnection();
        }
    }

    @Override
    public void ajouterArticle(Article article) {
        String sqlArticle = "INSERT INTO articles (nom, description, prix, quantite_stock, image_url, type) VALUES (?, ?, ?, ?, ?, ?)";
        try {
            checkConnection();
            try (PreparedStatement pstmt = connection.prepareStatement(sqlArticle, Statement.RETURN_GENERATED_KEYS)) {
                pstmt.setString(1, article.getNom());
                pstmt.setString(2, article.getDescription());
                pstmt.setDouble(3, article.getPrix());
                pstmt.setInt(4, article.getQuantiteStock());
                pstmt.setString(5, article.getImageUrl());
                pstmt.setString(6, article.getType());
                pstmt.executeUpdate();

                if (article instanceof Telephone) {
                    try (ResultSet rs = pstmt.getGeneratedKeys()) {
                        if (rs.next()) {
                            int id = rs.getInt(1);
                            Telephone tel = (Telephone) article;
                            String sqlTel = "INSERT INTO telephones (article_id, marque, modele, ram, stockage) VALUES (?, ?, ?, ?, ?)";
                            try (PreparedStatement pstmtTel = connection.prepareStatement(sqlTel)) {
                                pstmtTel.setInt(1, id);
                                pstmtTel.setString(2, tel.getMarque());
                                pstmtTel.setString(3, tel.getModele());
                                pstmtTel.setString(4, tel.getRam());
                                pstmtTel.setString(5, tel.getStockage());
                                pstmtTel.executeUpdate();
                            }
                        }
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Article> listerArticles() {
        List<Article> articles = new ArrayList<>();
        String sql = "SELECT a.*, t.marque, t.modele, t.ram, t.stockage FROM articles a LEFT JOIN telephones t ON a.id = t.article_id";
        try {
            checkConnection();
            try (Statement stmt = connection.createStatement();
                    ResultSet rs = stmt.executeQuery(sql)) {
                while (rs.next()) {
                    String type = rs.getString("type");
                    String imageUrl = rs.getString("image_url");
                    if ("TELEPHONE".equals(type)) {
                        Telephone tel = new Telephone(
                                rs.getInt("id"), rs.getString("nom"), rs.getString("description"),
                                rs.getDouble("prix"), rs.getInt("quantite_stock"), imageUrl,
                                rs.getString("marque"), rs.getString("modele"), rs.getString("ram"),
                                rs.getString("stockage"));
                        articles.add(tel);
                    } else {
                        Article art = new Article(
                                rs.getInt("id"), rs.getString("nom"), rs.getString("description"),
                                rs.getDouble("prix"), rs.getInt("quantite_stock"), imageUrl, type);
                        articles.add(art);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return articles;
    }

    @Override
    public Article trouverArticleParId(int id) {
        String sql = "SELECT a.*, t.marque, t.modele, t.ram, t.stockage FROM articles a LEFT JOIN telephones t ON a.id = t.article_id WHERE a.id = ?";
        try {
            checkConnection();
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setInt(1, id);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        String type = rs.getString("type");
                        if ("TELEPHONE".equals(type)) {
                            return new Telephone(
                                    rs.getInt("id"), rs.getString("nom"), rs.getString("description"),
                                    rs.getDouble("prix"), rs.getInt("quantite_stock"), rs.getString("image_url"),
                                    rs.getString("marque"), rs.getString("modele"), rs.getString("ram"),
                                    rs.getString("stockage"));
                        } else {
                            return new Article(
                                    rs.getInt("id"), rs.getString("nom"), rs.getString("description"),
                                    rs.getDouble("prix"), rs.getInt("quantite_stock"), rs.getString("image_url"), type);
                        }
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void modifierArticle(Article article) {
        String sql = "UPDATE articles SET nom = ?, description = ?, prix = ?, quantite_stock = ?, image_url = ? WHERE id = ?";
        try {
            checkConnection();
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setString(1, article.getNom());
                pstmt.setString(2, article.getDescription());
                pstmt.setDouble(3, article.getPrix());
                pstmt.setInt(4, article.getQuantiteStock());
                pstmt.setString(5, article.getImageUrl());
                pstmt.setInt(6, article.getId());
                pstmt.executeUpdate();

                if (article instanceof Telephone) {
                    Telephone tel = (Telephone) article;
                    String sqlTel = "UPDATE telephones SET marque = ?, modele = ?, ram = ?, stockage = ? WHERE article_id = ?";
                    try (PreparedStatement pstmtTel = connection.prepareStatement(sqlTel)) {
                        pstmtTel.setString(1, tel.getMarque());
                        pstmtTel.setString(2, tel.getModele());
                        pstmtTel.setString(3, tel.getRam());
                        pstmtTel.setString(4, tel.getStockage());
                        pstmtTel.setInt(5, tel.getId());
                        pstmtTel.executeUpdate();
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void supprimerArticle(int id) {
        String sql = "DELETE FROM articles WHERE id = ?";
        try {
            checkConnection();
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setInt(1, id);
                pstmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public int compterArticles() {
        String sql = "SELECT COUNT(*) FROM articles WHERE type = 'TELEPHONE'";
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

    @Override
    public int compterAccessoires() {
        String sql = "SELECT COUNT(*) FROM articles WHERE type = 'ACCESSOIRE'";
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

    @Override
    public List<Article> listerArticles(int page, int size) {
        List<Article> articles = new ArrayList<>();
        String sql = "SELECT a.*, t.marque, t.modele, t.ram, t.stockage FROM articles a LEFT JOIN telephones t ON a.id = t.article_id LIMIT ? OFFSET ?";
        try {
            checkConnection();
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setInt(1, size);
                pstmt.setInt(2, (page - 1) * size);
                try (ResultSet rs = pstmt.executeQuery()) {
                    while (rs.next()) {
                        String type = rs.getString("type");
                        String imageUrl = rs.getString("image_url");
                        if ("TELEPHONE".equals(type)) {
                            Telephone tel = new Telephone(
                                    rs.getInt("id"), rs.getString("nom"), rs.getString("description"),
                                    rs.getDouble("prix"), rs.getInt("quantite_stock"), imageUrl,
                                    rs.getString("marque"), rs.getString("modele"), rs.getString("ram"),
                                    rs.getString("stockage"));
                            articles.add(tel);
                        } else {
                            Article art = new Article(
                                    rs.getInt("id"), rs.getString("nom"), rs.getString("description"),
                                    rs.getDouble("prix"), rs.getInt("quantite_stock"), imageUrl, type);
                            articles.add(art);
                        }
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return articles;
    }

    @Override
    public int compterTousArticles() {
        String sql = "SELECT COUNT(*) FROM articles";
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
