package main.java.prog1;

import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Reading strings</strong><br/>
 *   Program to read input data <br/>
 *   <img src="../../../../javadoc/resources/P06_MessageThreeTimes.png"/>
 * </div>
 */
public class P06_MessageThreeTimes {

    public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      String palabra;
        System.out.println("Write a message:");
        palabra = scanner.nextLine();
        System.out.println(palabra);
        System.out.println(palabra);
        System.out.println(palabra);
        // Write your program here

    }
}
