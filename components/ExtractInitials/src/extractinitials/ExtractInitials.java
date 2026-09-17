/*Contributor
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package extractinitials;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class ExtractInitials {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         String newName = "", name = JOptionPane.showInputDialog("Enter the full name").toUpperCase();
      
         int pos = name.lastIndexOf(" ");
         String surname = name.substring(pos);
         name = name.substring(0,pos+1); //Remove the surname
         pos = name.indexOf(" ");
         newName = "" + name.charAt(0);
         while(pos >= 0)
         {
            name = name.substring(pos+1);
            if (name.length() > 0)
               newName += name.charAt(0); //add the initial to the newName
            pos = name.indexOf(" ");
         }
         newName+= surname;
         System.out.println ("The name with initials is " + newName);	
    }
    
}
