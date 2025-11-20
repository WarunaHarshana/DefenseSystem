/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Defence;

/**
 *
 * @author warun
 */
public class Starter {
    
    
    public static void main(String[] args){
    
       MainController mainController = new MainController();
       
       Helicopter helicopter = new Helicopter();
       
       Tank tank = new Tank();
       
       Submarine submarine = new Submarine();
       
       mainController.setLocation(20, 20);
       helicopter.setLocation(650, 20);
       tank.setLocation(20, 450);
       submarine.setLocation(650, 450);
       
       mainController.addObserver(helicopter);
       mainController.addObserver(tank);
       mainController.addObserver(submarine);
       
       helicopter.setMainController(mainController);
       tank.setMainController(mainController);
       submarine.setMainController(mainController);
        
    }
    
}
