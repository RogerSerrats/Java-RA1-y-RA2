package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, conditional, time logic <hr/><br/>
 * <img src="../../../../javadoc/resources/P17_NextSecond.png">
 */
public class P17_NextSecond {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
       System.out.println("Enter hours:");
       int horas = scanner.nextInt();
       System.out.println("Enter minutes:");
       int minutos = scanner.nextInt();
       System.out.println("Enter seconds:");
       int segundos = scanner.nextInt();
       segundos ++;
       if (segundos == 60){
        segundos = 0; 
        minutos ++;
       }
       if (minutos == 60){
         horas ++;
         minutos = 0;
       }
       if( horas == 24){
         horas = 0;
       }
      System.out.println("Time: " + horas + ":" + minutos + ":" + segundos);
    }
}
