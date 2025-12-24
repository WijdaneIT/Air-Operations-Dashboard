/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apprendrejava0212;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VolDAO {
    private static final String DB_URL = "jdbc:sqlite:C:\\Users\\wijda\\NetBeansProjects\\ApprendreJava0212\\projet_aviation\\data\\aviation_ops.db";
    private static final String TABLE_NAME = "vols"; // Ne pas oublier cette ligne !

    static {
        try {
            Class.forName("org.sqlite.JDBC"); 
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
    
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    public List<Vol> getHistoricalFlights(String numeroVol) throws SQLException {
        String sqlQuery = "SELECT * FROM " + TABLE_NAME + " WHERE numero_vol = ?";
        List<Vol> historique = new ArrayList<>();
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlQuery)) {
            pstmt.setString(1, numeroVol);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    historique.add(new Vol(
                        rs.getInt("id"), rs.getString("numero_vol"), rs.getString("date_vol"),
                        rs.getString("aeroport_depart"), rs.getString("aeroport_arrivee"),
                        rs.getInt("retard_minutes"), rs.getInt("distance_km")
                    ));
                }
            }
        } 
        return historique;
    }
// CETTE MÉTHODE MANQUAIT :
    public List<Vol> getAllFlights() throws SQLException {
        String sqlQuery = "SELECT * FROM " + TABLE_NAME;
        List<Vol> vols = new ArrayList<>();
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlQuery);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                vols.add(new Vol(
                    rs.getInt("id"),
                    rs.getString("numero_vol"),
                    rs.getString("date_vol"),
                    rs.getString("aeroport_depart"),
                    rs.getString("aeroport_arrivee"),
                    rs.getInt("retard_minutes"),
                    rs.getInt("distance_km")
                ));
            }
        }
        return vols;
    }
    public void insert(Vol vol) throws SQLException {
        String sql = "INSERT INTO " + TABLE_NAME + " (numero_vol, date_vol, aeroport_depart, aeroport_arrivee, retard_minutes, distance_km) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, vol.getNumeroVol()); 
            pstmt.setString(2, vol.getDateVol());
            pstmt.setString(3, vol.getAeroportDepart()); 
            pstmt.setString(4, vol.getAeroportArrivee());
            pstmt.setInt(5, vol.getRetardMinutes());
            pstmt.setInt(6, vol.getDistanceKm());
            pstmt.executeUpdate();
        }
    }
}