package main.java.prog1;

import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P30_Seconds2Minutes.png"/>
 * </div>
 */
public class P30_Seconds2Minutes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
       
        int minutos = scanner.nextInt();
        int horas = (minutos / 60);
        int minutos2 = minutos % 60;
        System.out.println(horas + " minutes and " + minutos2 + " seconds");
        // Write your program here
        
        scanner.close();
    }
}
