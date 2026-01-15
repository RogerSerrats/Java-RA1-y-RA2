package main.java.prog1;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Generate random numbers with Math</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P41_MathDiscount.png"/>
 * </div>
 */
public class P41_MathDiscount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        scanner.useLocale(Locale.US); // dot as decimal separator
   
        double precio = scanner.nextDouble();
        double descuento = random.nextDouble(1,10);       
        System.out.print(String.format(Locale.US ,"Discount: %.2f", descuento));
        System.out.println("%");
        double resta2 = precio / 100;
        double resta = resta2 * descuento;
        double resultado = precio - resta;
        System.out.println(String.format(Locale.US ,"Final price: %.2f", resultado));
        
        
        
        scanner.close();
    }

}
