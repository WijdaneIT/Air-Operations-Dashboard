/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apprendrejava0212;
import java.sql.SQLException;
import java.util.List;
/**
 *
 * @author wijda
 */
public class DAOTester {
    public static void main(String[] args){
        VolDAO dao = new VolDAO();
        FlightService service = new FlightService();
        try {
            System.out.println("--- OPERATIONS DASHBOARD---");
            List<Vol> tousLesVols = dao.getAllFlights();
            System.out.println("Analyse des vols de" + tousLesVols.size() + "vols en cours ...");
            
            double otp = service.calculateOTP(tousLesVols);
            System.out.println("---------------------------------------");
        System.out.printf("ON-TIME PERFORMANCE (OTP) : %.2f%%\n", otp);
        System.out.println("---------------------------------------");
         if(otp > 80) {
            System.out.println("Status: EXCELLENT OPERATIONAL EFFICIENCY");
        } else {
            System.out.println("Status: NEEDS IMPROVEMENT");
        }

    } catch (SQLException e) {
        System.err.println("Erreur lors de l'analyse : " + e.getMessage());  
            
        }
    }
}