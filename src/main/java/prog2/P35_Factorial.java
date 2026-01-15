package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, for loops
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P35_Factorial.png">
 */
public class P35_Factorial {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Give number: ");
        int numero = scanner.nextInt();
        int cuenta = 0;
        int suma = 1;
        while (cuenta < numero){ 
        cuenta++;
        suma = suma * cuenta;
        }
       System.out.println("Factorial: " + suma);
        
    }
}
