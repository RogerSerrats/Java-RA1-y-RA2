package main.java.prog1;

import java.util.Random;

/**
 * <div class="block">
 * <strong>Generate random numbers with Random</strong><br/>
 * Program to calculate data<br/>
 * <img src="../../../../javadoc/resources/P43_LotterySimulator.png"/>
 * </div>
 */
public class P43_LotterySimulator {

    public static void main(String[] args) {
        Random random = new Random();

        int numero1 = random.nextInt(1,49);
        int numero2 = random.nextInt(1,49);
        int numero3 = random.nextInt(1,49);
        int numero4 = random.nextInt(1,49);
        int numero5 = random.nextInt(1,49);
        int numero6 = random.nextInt(1,49);
        
        System.out.println("Your numbers: " + numero1 + " " + numero2 + " " + numero3 + " " + numero4 + " " + numero5 + " " + numero6);
    }
}
