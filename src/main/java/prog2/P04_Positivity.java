package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, else command <hr/><br/>
 * <img src="../../../../javadoc/resources/P04_Positivity.png">
 */
public class P04_Positivity {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

      System.out.println("Give a nummber:");
       int vel = scan.nextInt();
       boolean maximo = vel > 0;
       
       if (maximo == true){
       System.out.println("The number is positive.");
       }
       else{
          System.out.println("The number is not positive.");  
       }
       
    }
}
