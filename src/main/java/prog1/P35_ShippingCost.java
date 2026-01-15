package main.java.prog1;
import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P35_ShippingCost.png"/>
 * </div>
 */
public class P35_ShippingCost {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
       int numero = scanner.nextInt();
       boolean verdad = numero > 100 ;
       System.out.println(verdad);
       
        scanner.close();
    }
}
