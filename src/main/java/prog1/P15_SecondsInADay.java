package main.java.prog1;

import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data <br/>
 *   <img src="../../../../javadoc/resources/P15_SecondsInADay.png"/>
 * </div>
 */
public class P15_SecondsInADay {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
       
        int dia;
        int segundos = 86400;
        System.out.println("How many days would you like to convert to seconds?");
        dia= scanner.nextInt();
        System.out.println(dia*segundos );
        
        
    }
}
