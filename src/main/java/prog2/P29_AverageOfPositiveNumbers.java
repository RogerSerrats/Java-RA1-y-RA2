package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, while loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P29_AverageOfPositiveNumbers.png">
 */
public class P29_AverageOfPositiveNumbers {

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
        else if (hola > 0){
            centinela++;
            centinela2 = centinela2 + hola;
        }
        }
        if (centinela == 0){
         System.out.println("Cannot calculate the average");   
        }
        else{
        double media = centinela2 / centinela;
        System.out.println(media);
        }
        
    }
}
