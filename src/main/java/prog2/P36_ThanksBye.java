package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, for loops
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P36_ThanksBye.png">
 */
public class P36_ThanksBye {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
       int pares=0;
       int impares=0;
       double centinela = 0;
       double centinela2 = 0;
        boolean centinelavol = false;
        System.out.println("Give numbers: ");
        while (centinelavol == false){
          double hola = scanner.nextInt();
          
        if (hola == -1){
            System.out.println("Thx! Bye!");
            centinelavol = true;
        } 
        else{
            centinela++;
            centinela2= centinela2 + hola;
            double par = hola % 2;
         if(par == 0){
          pares++;   
         }
         else if (par !=0){
             impares++;
         }
        }
        }
        System.out.println("Sum: " + (int)centinela2);
        System.out.println("Numbers: " + (int)centinela);
        double media = centinela2 / centinela;
        
        System.out.println("Average: " + media);
        
        System.out.println("Even: " + pares);
        System.out.println("Odd: " + impares);
    }
}
