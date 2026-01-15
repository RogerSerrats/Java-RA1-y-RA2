package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, for loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P30_Counting.png">
 */
public class P30_Counting {

    public static void main(String[] args) {
    	Scanner scanner = new Scanner(System.in);
        
        int numero = scanner.nextInt();
        int regreso = 0;
        while(numero >= regreso){
        System.out.println(regreso);
        regreso++;
        }
        
    }
}
