package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, logical operator <hr/><br/>
 * <img src="../../../../javadoc/resources/P14_LeapYear.png">
 */
public class P14_LeapYear {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
       System.out.println("Give a year: ");
     int minutos = scan.nextInt();
        int minutos2 = minutos % 4;
        int minutos3 = minutos % 100;
        int minutos4 = minutos % 400;
        boolean verdad = (minutos2 == 0);
        boolean verdad2 = minutos3 + minutos4 == 0;
    if ((verdad == true|verdad2 == true) & minutos != 1900){
     System.out.println("The year is a leap year.");
    }
    else {
    System.out.println("The year is not a leap year.");
    }  
    }
}
