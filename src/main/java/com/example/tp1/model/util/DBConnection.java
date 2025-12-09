package com.example.tp1.model.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//Classe Singleton
public class DBConnection {
    // Instance unique
    private static DBConnection instance;
    private final Connection connection;

    // Constructeur privé pour empêcher l'instanciation
    private DBConnection() throws SQLException {
        try {
            // Optionnel : pas obligatoire pour les drivers modernes
            // Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/tp";
            String user = "root";
            String password = "";
            this.connection = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to database.");
        } catch (SQLException e) {
            System.out.println("Erreur lors de la connexion à la DB");
            throw e;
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