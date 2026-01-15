package main.java.prog1;

import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data <br/>
 *   <img src="../../../../javadoc/resources/P23_SimpleCalculator.png"/>
 * </div>
 */
public class P23_SimpleCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

       System.out.println("Give the first number:");
       int numero1 = scanner.nextInt();
       System.out.println("Give the second number:");
       int numero2 = scanner.nextInt();
       int suma = (numero1 + numero2);
       int multi = (numero1 * numero2);
       double divi = (numero1 / numero2);
       int resta = (numero1 - numero2);
       System.out.println(numero1+" + "+numero2 + " = " + suma);
       System.out.println(numero1+" - "+numero2 + " = " + resta);       
       System.out.println(numero1+" * "+numero2 + " = " + multi);
       System.out.println(numero1+" / "+numero2 + " = " + divi);
    }
}
