package com.formation.student.atelierformationetudiant.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
//Classe Singleton
public class DBConnection {
    // Instance unique
    private static DBConnection instance;
    private Connection connection;
    private final String url = "jdbc:mysql://localhost:3306/formation_db";
    private final String user = "root";
    private final String password = "Manar132004";

    // Constructeur privé pour empêcher l'instanciation
    private DBConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // obligatoire ici
            connection = DriverManager.getConnection(url, user, password);
            System.out.println(" Connexion MySQL réussie !");
        } catch (Exception e) {
            System.out.println(" Erreur connexion : " + e.getMessage());
        }

    }

    // Méthode pour récupérer l’instance unique
    public static DBConnection getInstance() throws SQLException {
        if (instance == null) {
            instance = new DBConnection();
        }
        return instance;
    }

    // Getter pour la connection
    public Connection getConnection() {
        return connection;
    }
}