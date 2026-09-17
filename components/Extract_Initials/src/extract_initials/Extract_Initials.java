/*Contributor 08/12/21 ( Please excuse the program name as i have another extract initials program
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package extract_initials;
import javax.swing.*;
import java.util.*;
/**
 *
 * @author Contributor
 */
public class Extract_Initials {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
 String newName = "", name = JOptionPane.showInputDialog("Enter the full name").toUpperCase();
 int pos = name.lastIndexOf(" ");
 String surname = name.substring(pos);
 name = name.substring(0,pos+1); 
 Scanner scStr = new Scanner (name).useDelimiter(" ");   
 while (scStr.hasNext ())
 { newName = newName + scStr.next ().charAt(0);
 }
 newName+= surname;
 System.out.println ("The name with initials is " + newName);	
 
    }
    
}
