package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, switch statement <hr/><br/>
 * <img src="../../../../javadoc/resources/P18_NumberToWord.png">
 */
public class P18_NumberToWord {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

       System.out.println("Enter a numeric grade between 0 and 10:");
       int numero = scanner.nextInt();
      
       if (numero == 1){
        System.out.println("ONE");   
       } 
       
       if (numero == 0){
        System.out.println("ZERO");   
       } 
       if (numero == 2){
        System.out.println("TWO");   
       } 
       if (numero == 3){
        System.out.println("THREE");   
       } 
       if (numero == 4){
        System.out.println("FOUR");   
       }
       if (numero == 5){
        System.out.println("FIVE");   
       }
       if (numero == 6){
        System.out.println("SIX");   
       }
       if (numero == 7){
        System.out.println("SEVEN");
       } 
       if (numero == 8){
        System.out.println("EIGHT");   
       }
       if (numero == 9){
        System.out.println("NINE");   
       }
       if (numero == 10){
        System.out.println("TEN");   
       } 
      
      if(numero < 0 | numero > 10) {
          System.out.println("Invalid grade.");
      }
    }
}
