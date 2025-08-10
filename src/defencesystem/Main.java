/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package defencesystem;

/**
 *
 * @author Neendu
 */
public class Main {
    public static void main(String[] args) {
        MainController mainController = new MainController();
        Submarine submarine = new Submarine();
        Tank tank = new Tank();
        Helicopter helicopter = new Helicopter();
        
        // Set the mainController reference for observers FIRST
        submarine.setMainController(mainController);
        tank.setMainController(mainController);
        helicopter.setMainController(mainController);
        
        // Add all observers to the main controller AFTER setting the reference
        mainController.addObserver(submarine);
        mainController.addObserver(tank);
        mainController.addObserver(helicopter);
        
        // Make all windows visible LAST
        mainController.setVisible(true);
        submarine.setVisible(true);
        tank.setVisible(true);
        helicopter.setVisible(true);
    }
}
