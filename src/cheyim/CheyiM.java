/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cheyim;
import java.util.Scanner;
public class CheyiM {
    
    public static void main(String[] args) 
            
    {
        Scanner user_input= new Scanner(System.in);
        String first_name;
        System.out.println("Enter your name");
        first_name=user_input.next();
        
        String family_name;
        System.out.println("Enter your family name");
        family_name=user_input.next();
        
        String boyfriends_name;
        System.out.println("Enter your boyfriends name");
         boyfriends_name=user_input.next();
         
         String anniversary_name;
         System.out.println("anniversay name");
         anniversary_name=user_input.next();
         
         String full_name;
       full_name= first_name+ family_name+ boyfriends_name+ anniversary_name;
       System.out.println("you are"+ full_name);
    }
    
}
