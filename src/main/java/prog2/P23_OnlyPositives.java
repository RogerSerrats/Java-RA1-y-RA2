    package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, while loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P23_OnlyPositives.png">
 */
public class P23_OnlyPositives {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
       while (true){
        System.out.println("Give a number:");
        int hola = scanner.nextInt();
        boolean verdad = hola == 0;
            
         if (hola < 0){
        System.out.println("Unsuitable number");
            }
         if(hola > 0){
            System.out.println(hola * hola);
         }  
         if(verdad == true){
         break;
         } 
        }
        
    }
}
