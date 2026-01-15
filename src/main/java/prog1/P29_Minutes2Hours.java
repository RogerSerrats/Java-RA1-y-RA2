package main.java.prog1;

import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P29_Minutes2Hours.png"/>
 * </div>
 */
public class P29_Minutes2Hours {

	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int minutos = scanner.nextInt();
        int horas = (minutos / 60);
        int minutos2 = minutos % 60;
        
       
       System.out.println(horas + " hours and " + minutos2 + " minutes");
        
        scanner.close();
    }
}
