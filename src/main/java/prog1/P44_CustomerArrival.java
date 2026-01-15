package main.java.prog1;

import java.util.Locale;
import java.util.Random;

/**
 * <div class="block">
 * <strong>Generate random numbers with Random and increments
 * operator</strong><br/>
 * Program to calculate data<br/>
 * <img src="../../../../javadoc/resources/P44_CustomerArrival.png"/>
 * </div>
 */
public class P44_CustomerArrival {

    public static void main(String[] args) {
        Random random = new Random();
        
        int numero1 = random.nextInt(1,10);
        System.out.println("Customer 1 arrived at minute: " + numero1);
        int numero2 = random.nextInt(1,10);
        int suma1 = numero1 + numero2 ;
        System.out.println("Customer 2 arrived at minute: " + suma1);
        int numero3 = random.nextInt(1,10);
        int suma2 = suma1 + numero3 ;
        System.out.println("Customer 3 arrived at minute: " + suma2);
        int numero4 = random.nextInt(1,10);
        int suma3 = suma2 + numero4 ;
        System.out.println("Customer 4 arrived at minute: " + suma3);
        int numero5 = random.nextInt(1,10);
        int suma4 = suma3 + numero5 ;
        System.out.println("Customer 5 arrived at minute: " + suma4);

        double media1 = (numero1+numero2+numero3+numero4+numero5);
        double media2 = (media1 / 5);
       System.out.print(String.format(Locale.US ,"Average waiting time: %.2f",media2));
       System.out.println(" minutes");
    }
}
