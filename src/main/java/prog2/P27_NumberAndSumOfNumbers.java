package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, do while loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P27_NumberAndSumOfNumbers.png">
 */
public class P27_NumberAndSumOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int centinela = 0;
        int centinela2 = 0;
        boolean centinelavol = false;
        while (centinelavol == false){
          System.out.println("Give a number: ");
          int hola = scanner.nextInt();
          
        if (hola == 0){
            centinelavol = true;
        } 
        else{
            centinela++;
            centinela2 = centinela2 + hola;
        }
        }
        
        System.out.println("Number of numbers: " + centinela);
        System.out.println("Sum of the numbers: " + centinela2);
    }
}
