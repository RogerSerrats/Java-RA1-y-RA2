package main.java.prog1;

import java.util.Locale;
import java.util.Scanner;

/**
 * <div class="block">
 * <strong>Operators</strong><br/>
 * Program to calculate data <br/>
 * <img src="../../../../javadoc/resources/P26_RectanglePrecision.png"/>
 * </div>
 */
public class P26_RectanglePrecision {
// Saltado por falta de temario
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US); // dot as decimal separator
        
        double numero1 = scanner.nextDouble();
        double numero2 = scanner.nextDouble();
        double elevado = (numero1 * numero2);
        System.out.println(String.format(Locale.US ,"%.2f", elevado));
    }
}
