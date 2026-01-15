package main.java.prog1;

import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Generate random numbers with Random</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P42_RandomDiscount.png"/>
 * </div>
 */
public class P42_RandomDiscount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US); // dot as decimal separator
        Random random = new Random();
        
        double precio = scanner.nextDouble();
        int descuento = random.nextInt(1,10);       
        System.out.println("Discount: " + descuento + "%");
        
        double resta2 = precio / 100;
        double resta = resta2 * descuento;
        double resultado = precio - resta;
        System.out.println(String.format(Locale.US ,"Final price: %.2f", resultado));

        // Write your program here
        

        scanner.close();
    }
}
