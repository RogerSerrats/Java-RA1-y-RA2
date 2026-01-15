package main.java.prog1;
import java.util.Locale;
import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P34_PriceWithVAT.png"/>
 * </div>
 */
public class P34_PriceWithVAT {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US); // dot as decimal separator
        double precio = scanner.nextDouble();
        double iva = precio / 100;
        double iva2 = iva * 21;
        double resultado = (precio + iva2);
        System.out.println(String.format(Locale.US ,"Total price with VAT: %.2f", resultado));
        // Write your program here
        
        scanner.close();
    }
}
