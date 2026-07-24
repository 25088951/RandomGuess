/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package random.guess;

/**
 *
 * @author 25088951
 */
import javax.swing.JOptionPane;

public class RandomGuess {

     public static void main(String[] args) { 
         
         JOptionPane.showMessageDialog(null,
                 "look a number from 1-10 ."); 
         
         int randomNumber = 1 + (int)(Math.random() * 10);
         
         JOptionPane.showMessageDialog(null,
                 "The number is" + randomNumber);
         
         System.exit(0);
     }
}