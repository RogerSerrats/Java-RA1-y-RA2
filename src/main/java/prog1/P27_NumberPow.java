package main.java.prog1;

import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Type conversions</strong><br/>
 *   Program to calculate data with Math methods<br/>
 *   <img src="../../../../javadoc/resources/P27_NumberPow.png"/>
 * </div>
 */
public class P27_NumberPow {
// Saltado por falta de temario
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

       int numero1 = scanner.nextInt();
      double elevado = java.lang.Math.pow(numero1, 2);
      double cubo = java.lang.Math.pow(numero1, 3);
      double cuarta = java.lang.Math.pow(numero1, 4); 
        System.out.println((int)elevado);
        System.out.println((int)cubo);
        System.out.println((int)cuarta);
        scanner.close();
    }
}
