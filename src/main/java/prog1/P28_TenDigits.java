package main.java.prog1;

import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P28_TenDigits.png"/>
 * </div>
 */
public class P28_TenDigits {
// Saltado por falta de temario
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
    int numero1 = scanner.nextInt();
    int resultado = (numero1 % 100)/10;
    System.out.println(resultado);
        // Write your program here
        // Read number
        
        // Calculate ten digit using remainder operator

        // Print ten digits of number
        
        scanner.close();
    }
}
