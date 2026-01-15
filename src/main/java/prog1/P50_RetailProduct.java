package main.java.prog1;

import java.util.Locale;

/**
 * <div class="block">
 *   <strong>Business logic with Math.round</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P50_RetailProduct.png"/>
 * </div>
 */
public class P50_RetailProduct {
    public static final double BASE_COST = 50.0;
    public static final double PACKAGING_COST = 7.0;
    public static final double MARKETING_COST = 3.0;
    public static final double RETAIL_PRICE = 80.0;
    public static final double DISCOUNT_RATE = 0.15; // 15%
    public static final double TAX_RATE = 0.08;      // 8%

    public static void main(String[] args) {
    double coste = BASE_COST + PACKAGING_COST + MARKETING_COST;
    double divi = RETAIL_PRICE / 100;
    double multi = divi * 15;
    double resta = RETAIL_PRICE - multi;
    double divi2 = resta / 100;
    double multi2 = divi2 *8;
    double resta2 = resta + multi2;
    double provecho = resta2 - coste;
    double divi3 = coste / resta2;
    double multi3 = divi3* 100;
    double porcentaje = 100 - multi3;
    System.out.println(String.format(Locale.US ,"Final selling price: $%.2f",resta2));
    System.out.println(String.format(Locale.US ,"Total cost price: $%.2f",coste));
    System.out.println(String.format(Locale.US ,"Net profit: $%.2f",provecho));
    System.out.print(String.format(Locale.US ,"Profit margin: %.2f",porcentaje));
    System.out.println("%");
    }

}
