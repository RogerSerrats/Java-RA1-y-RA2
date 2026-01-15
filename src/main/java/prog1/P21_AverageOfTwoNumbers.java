package main.java.prog1;

import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data <br/>
 *   <img src="../../../../javadoc/resources/P21_AverageOfTwoNumbers.png"/>
 * </div>
 */
public class P21_AverageOfTwoNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Give the first number:");
       double numero1 = scanner.nextInt();
       System.out.println("Give the second number:");
       double numero2 = scanner.nextDouble();
       double suma = (numero1 + numero2);
       double division = (suma/2);
       System.out.println("The average is " + division);
        // Write your program here
        

    }
}
