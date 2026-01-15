package main.java.prog1;

import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data <br/>
 *   <img src="../../../../javadoc/resources/P25_SquareRootOfSum.png"/>
 * </div>
 */
public class P25_SquareRootOfSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
       int numero1 = scanner.nextInt();
       int numero2 = scanner.nextInt();
       int suma = (numero1 + numero2); 
       double raiz = Math.sqrt(suma);
       System.out.println(raiz);
       
    }
}
