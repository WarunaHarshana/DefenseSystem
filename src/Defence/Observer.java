/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Defence;

/**
 *
 * @author warun
 */
public interface Observer {
    
    void updateArea(boolean isCleared);
    void sendMsg(String msg);
    void sendMyDetails(); 
    void setStrength(Strength strength);
}
    
    

