package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, else command <hr/><br/>
 * <img src="../../../../javadoc/resources/P09_ComparingNumbers.png">
 */
public class P09_ComparingNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int numero1 = scanner.nextInt();
        int numero2 = scanner.nextInt();
        
       if (numero1 > numero2){
       System.out.println(numero1 + " is greater than " + numero2 + ".");
        }
       if (numero2 > numero1){
       System.out.println(numero1 + " is smaller than " + numero2 + ".");
        }
       if (numero2 == numero1){
       System.out.println(numero2 + " is equal to " + numero1 + ".");
        }
        
        
    }
}
