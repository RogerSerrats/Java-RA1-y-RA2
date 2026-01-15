package main.java.prog1;

import java.util.Locale;
import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Reading different data</strong><br/>
 *   Program to input different data as a part of output <br/>
 *   <img src="../../../../javadoc/resources/P14_DifferentTypesOfInput.png"/>
 * </div>
 */
public class P14_DifferentTypesOfInput {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);
        String palabra;
        int numero;
        double decimal;
      
         System.out.println("Give a string:");
         palabra = scanner.nextLine();
         System.out.println("Give an integer:");
         numero = scanner.nextInt();
         System.out.println("Give a double:");
         decimal = scanner.nextDouble();
         System.out.println("Give a boolean:");
         boolean btol = scanner.nextBoolean();
         System.out.println("You gave the string "+ palabra +"\nYou gave the integer " + numero + "\nYou gave the double "+ decimal +"\nYou gave the boolean " + btol);
         
        

    }
}
