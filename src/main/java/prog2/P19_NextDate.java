package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b>: flow control, date logic (fixed 30-day months)<br/>
 * <img src="../../../../javadoc/resources/P19_NextDate.png"/>
 */
public class P19_NextDate {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

       System.out.println("Enter day:");
       int segundos = scanner.nextInt();
       System.out.println("Enter moth:");
       int minutos = scanner.nextInt();
       System.out.println("Enter year:");
       int horas = scanner.nextInt();
       segundos ++;
       if (segundos >= 30){
        segundos = 1; 
        minutos ++;
       }
       if (minutos >= 12){
         horas ++;
         minutos = 1;
       }
       if (horas <=0){
           horas = 1;
       } 
      System.out.println(segundos + "/" + minutos + "/" + horas);
       
    }
}
