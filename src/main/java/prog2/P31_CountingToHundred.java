package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, for loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P31_CountingToHundred.png">
 */
public class P31_CountingToHundred {

    public static void main(String[] args) {
    	Scanner scanner = new Scanner(System.in);        

        int numero = scanner.nextInt();
        int regreso = numero;
        while(100 >= regreso){
        System.out.println(regreso);
        regreso++;
        }
        
    }
}
