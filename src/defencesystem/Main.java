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
        
        mainController.setVisible(true);
        submarine.setVisible(true);
        tank.setVisible(true);
        helicopter.setVisible(true);
        
        mainController.addObserver(submarine);
    }
}
