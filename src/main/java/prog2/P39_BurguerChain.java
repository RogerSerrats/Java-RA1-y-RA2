package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, for nested loops
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P39_BurguerChain.png">
 */
public class P39_BurguerChain {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int restaurants = 3;
        int days = 7;
        int restaurante = 1;
        int dias = 1;
        int ventast =0;
        int ventasr =0;
        int ventas = 0;
        System.out.println("Weekly Burger Sales Report");
        while (restaurante < 4){
         System.out.println("Restaurant " + restaurante + ":");
         while(dias < 8){
         System.out.println("Enter sales for day " + dias + ":");
         ventas = scanner.nextInt();
         if(ventas > 49){
             System.out.println(ventas);
             ventast = ventast + ventas;
             ventasr = ventasr + ventas;
             dias++;
         }
         else if (ventas <= 49){
         System.out.println(ventas + "!");
         ventast = ventast + ventas;
         ventasr = ventasr + ventas;
         dias++;
         }
            
         }
         restaurante++;
         dias=1;
        System.out.println("Total: " +  ventasr + " burgers");
        ventasr = 0;
        }
        
        System.out.println("Total: " +  ventast + " burgers");
        
        
    }
}
