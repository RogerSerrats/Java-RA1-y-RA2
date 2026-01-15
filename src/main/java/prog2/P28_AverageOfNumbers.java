package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, do while loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P28_AverageOfNumbers.png">
 */
public class P28_AverageOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

       double centinela = 0;
       double centinela2 = 0;
       boolean centinelavol = false;
        
        while (centinelavol == false){
        System.out.println("Give a number: ");
        double hola = scanner.nextDouble();
          
        if (hola == 0){
            centinelavol = true;
        } 
        else{
            centinela++;
            centinela2 = centinela2 + hola;
        }
        }
        if (centinela == 0){
         System.out.println("Average of the numbers: " + centinela);   
        }
        else{
        double media = centinela2 / centinela;
        System.out.println("Average of the numbers: " + media);
        }
        
    }
}
