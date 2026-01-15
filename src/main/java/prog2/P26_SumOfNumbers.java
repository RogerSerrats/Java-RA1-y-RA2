package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, while loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P26_SumOfNumbers.png">
 */
public class P26_SumOfNumbers {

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
            centinela= centinela + hola;
        }
        }
        
        System.out.println("Sum of the numbers: " + centinela);
        
    }
}
