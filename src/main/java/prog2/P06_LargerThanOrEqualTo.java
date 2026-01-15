package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, else command <hr/><br/>
 * <img src="../../../../javadoc/resources/P06_LargerThanOrEqualTo.png">
 */
public class P06_LargerThanOrEqualTo {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Give the first number:");
        int numero1 = scan.nextInt();
        System.out.println("Give the second number:");
        int numero2 = scan.nextInt();
        
        if (numero1 > numero2){
          System.out.println("Greater number is: " + numero1);  
        }
        if (numero2 > numero1){
          System.out.println("Greater number is: " + numero2);  
        }
        if (numero2 == numero1){
          System.out.println("The numbers are equal!");  
        }
    }
}
