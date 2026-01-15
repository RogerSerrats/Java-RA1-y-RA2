package main.java.prog1;

import java.util.Random;

/**
 * <div class="block">
 * <strong>Generate random numbers with Random and increments
 * operator</strong><br/>
 * Program to calculate data<br/>
 * <img src="../../../../javadoc/resources/P45_WeeklySales.png"/>
 * </div>
 */
public class P45_WeeklySales {

    public static void main(String[] args) {
        Random random = new Random();
        int numero1 = random.nextInt(50,200);
        System.out.println("Day 1: $" + numero1);
        int numero2 = random.nextInt(50,200);
        System.out.println("Day 2: $" + numero2);
        int numero3 = random.nextInt(50,200);
        System.out.println("Day 3: $" + numero3);
        int numero4 = random.nextInt(50,200);
        System.out.println("Day 4: $" + numero4);
        int numero5 = random.nextInt(50,200);
        System.out.println("Day 5: $" + numero5);
        int numero6 = random.nextInt(50,200);
        System.out.println("Day 6: $" + numero6);
        int numero7 = random.nextInt(50,200);
        System.out.println("Day 7: $" + numero7);
        int total = (numero1+numero2+numero3+numero4+numero5+numero6+numero7);
        System.out.println("Total sales this week(7 days): $" + total);
        // Write your program here
        
    }

}
