/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apprendrejava0212;

import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import java.sql.SQLException;
import java.util.List;

public class FlightPredictorController {

    // On utilise notre DAO déjà prêt
    private final VolDAO volDAO = new VolDAO();

    @FXML 
    private void handlePredictButtonAction(ActionEvent event) {
        System.out.println("Bouton Rechercher cliqué !");

        String flightNumber = "1542"; // Plus tard, on récupérera ceci depuis un TextField

        try {
            // AU LIEU DE FAIRE DU SQL ICI, ON APPELLE LE DAO
            List<Vol> historique = volDAO.getHistoricalFlights(flightNumber);

            System.out.println("Historique pour le vol " + flightNumber + " :");

            if (historique.isEmpty()) {
                System.out.println("Aucune donnée trouvée.");
            } else {
                for (Vol v : historique) {
                    System.out.println(" - Date: " + v.getDateVol() + ", Retard: " + v.getRetardMinutes() + " minutes");
                }
            }

        } catch (SQLException e) {
            System.err.println("Erreur via le DAO : " + e.getMessage());
        }
    }
}