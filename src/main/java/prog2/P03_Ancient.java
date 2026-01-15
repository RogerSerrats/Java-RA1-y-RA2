package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, comparison operators <hr/><br/>
 * <img src="../../../../javadoc/resources/P03_Ancient.png">
 */
public class P03_Ancient {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

       System.out.println("Give a year:");
       int vel = scan.nextInt();
       boolean maximo = vel < 2015;
       
       if (maximo == true){
       System.out.println("Ancient history!");
       }
    }
}
