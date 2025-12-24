/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apprendrejava0212;
import java.util.List;
/**
 *
 * @author wijda
 */
public class FlightService {
    
    public double calculateOTP(List<Vol> vols){
        if (vols.isEmpty())
            return 0.0;
        
        int onTimeCount = 0;
        
        for (Vol v : vols){
            if (!v.isDelayed()){
                onTimeCount++;
                
            }
        }
        return ((double) onTimeCount / vols.size()) * 100;
    }
    
}
