package main.java.prog1;

import java.util.Locale;

/**
 * <div class="block">
 *   <strong>Business logic</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P46_OvertimePay.png"/>
 * </div>
 */
public class P46_OvertimePay {
    public static final String EURO_SYMBOL = "\u20AC";
    
    public static void main(String[] args) {       
    	
        int sueldo = 20;
        int hours = 10;
        double multi = 1.5;
        int bonus = 100;
        double salario1 = hours * sueldo;
        double salario2 = salario1 * multi;
        System.out.println(String.format(Locale.US ,"Overtime pay: %.1f"  , salario2) + "\u20AC");
      
        double salario3 = salario2 + bonus;
        System.out.print(String.format(Locale.US ,"Total pay including bonus: %.1f",salario3));
        System.out.println("\u20AC");
        
    	// Write your program here
        
    }
}
