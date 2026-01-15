package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, logical operator <hr/><br/>
 * <img src="../../../../javadoc/resources/P13_CheckingTheAge.png">
 */
public class P13_CheckingTheAge {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        
     System.out.print("How old are you? ");
     int minutos = scan.nextInt();
     
    if (minutos >=0 & minutos <= 120){
     System.out.println("Ok");
    }
    else {
    System.out.println("Impossible!");
    }   
    }
}
