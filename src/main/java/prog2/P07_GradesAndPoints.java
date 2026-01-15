package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, else command <hr/><br/>
 * <img src="../../../../javadoc/resources/P07_GradesAndPoints.png">
 */
public class P07_GradesAndPoints {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Give point[0-100]:");
        int nota = scan.nextInt();
        
        if (nota < 0){
         System.out.println("Grade: impossible!");  
        }
        if (nota >= 0 & nota < 50){
         System.out.println("Grade: failed");  
        }
        if (nota >= 50 & nota < 60){
         System.out.println("Grade: 1");  
        }
         if (nota >= 60 & nota < 70){
         System.out.println("Grade: 2");  
        }
         if (nota >= 70 & nota < 80){
         System.out.println("Grade: 3");  
        }
         if (nota >= 80 & nota < 90){
         System.out.println("Grade: 4");  
        }
         if (nota >= 90 & nota <= 100){
         System.out.println("Grade: 5");  
        }
        if (nota > 100){
         System.out.println("Grade: incredible!");
        }
        
    }
}
