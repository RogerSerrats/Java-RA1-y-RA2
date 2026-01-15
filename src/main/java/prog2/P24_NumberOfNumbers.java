package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, while loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P24_NumberOfNumbers.png">
 */
public class P24_NumberOfNumbers {
 public static int BASE_COST = 0;
 public static boolean VERDAD ;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int centinela = 0;
        boolean centinelavol = false;
        while (centinelavol == false){
          System.out.println("Give a number: ");
          int hola = scanner.nextInt();
          
        if (hola == 0){
            centinelavol = true;
        } 
        else{
            centinela++;
        }
        }
        
        System.out.println("Number of numbers: " + centinela);
    }
}
