package main.java.prog1;

import java.util.Locale;
import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Business logic</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P49_ProfitMargin.png"/>
 * </div>
 */

public class P49_ProfitMargin {
	public static void main(String[] args) {
        // Define constants for fixed values
        final double COST_PRICE = 40.0;
        final double SELLING_PRICE = 60.0;
        final double SHIPPING_COST = 5.0;   
        final double MARKETING_COST = 2.0;  
        final double DISCOUNT_RATE = 0.12;  
        
        double divi = SELLING_PRICE / 100;
        double multi = divi * 12;
        double resta = SELLING_PRICE - multi;
        double divi2 = COST_PRICE / resta;
        double multi2 = divi2 * 100;
        double porcentaje = 100-multi2;
        System.out.print(String.format(Locale.US ,"Profit margin: %.2f",porcentaje));
        System.out.println("%");
        

        // Print profit margin formatted to 2 decimal places
    }

}
