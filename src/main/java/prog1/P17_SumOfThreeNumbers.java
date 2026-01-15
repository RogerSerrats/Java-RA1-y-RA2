package main.java.prog1;

import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data <br/>
 *   <img src="../../../../javadoc/resources/P17_SumOfThreeNumbers.png"/>
 * </div>
 */
public class P17_SumOfThreeNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

       System.out.println("Give the first number:");
       int numero1 = scanner.nextInt();
       System.out.println("Give the second number:");
       int numero2 = scanner.nextInt();
       int suma = (numero1 + numero2);
       System.out.println("Give the third number:");
       int numero3 = scanner.nextInt();
       int suma2 = (suma + numero3);
       System.out.println("The sum of the numbers is " + suma2);
       

    }
}
