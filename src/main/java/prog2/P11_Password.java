package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, else command <hr/><br/>
 * <img src="../../../../javadoc/resources/P11_Password.png">
 */
public class P11_Password {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Password?");
        String contra = scan.nextLine();
        boolean bien = contra.equals("Caput Draconis");
        
        if (bien == true){
            System.out.println("Welcome!");
        }
        else{
        System.out.println("Off with you!");
        }
        }
}
