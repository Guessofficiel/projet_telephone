package com.smartphonehub.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe utilitaire pour gérer la connexion à la base de données MySQL.
 * Utilise le pattern Singleton pour garantir une seule instance de connexion.
 */
public class DBConnection {
    // Informations de connexion (XAMPP par défaut)
    private static final String URL = "jdbc:mysql://localhost:3306/smartphone_hub_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    private static Connection connection = null;

    /**
     * Méthode statique pour obtenir l'instance de connexion.
     * @return Connection object
     */
    public static Connection getConnection() {
        if (connection == null) {
            try {
                // Charger le driver JDBC
                Class.forName(DRIVER);
                // Créer la connexion
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Connexion réussie à la base de données !");
            } catch (ClassNotFoundException e) {
                System.err.println("Erreur : Driver MySQL non trouvé. " + e.getMessage());
            } catch (SQLException e) {
                System.err.println("Erreur de connexion SQL : " + e.getMessage());
            }
        }
        return connection;
    }

    /**
     * Méthode pour fermer la connexion si nécessaire.
     */
    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                connection = null;
            } catch (SQLException e) {
                System.err.println("Erreur lors de la fermeture de la connexion : " + e.getMessage());
            }
        }
    }
}
