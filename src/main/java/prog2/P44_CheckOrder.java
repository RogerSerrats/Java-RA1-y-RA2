package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> array, get and set values
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P44_CheckOrder.png">
 */
public class P44_CheckOrder {

    public static void main(String[] args) {
       int[] numbers = new int[5];
       Scanner scanner = new Scanner(System.in);
       int n =0;
       int cuenta=0;
       int numero =0;
       boolean verdad = false;
       System.out.println("Reading numbers: ");
        while (cuenta <5){
        System.out.println("Number: ");
        numero = scanner.nextInt();
        numbers[n] = numero;    
        cuenta++;
        n++;
        }
       if (numbers[0]< numbers[1]& numbers[1]<numbers[2]& numbers[2]<numbers[3]& numbers[3]< numbers[4]){
        System.out.println("Increasing sequence.");
        verdad= true;
       }
       else if(numbers[0]> numbers[1]& numbers[1]>numbers[2]& numbers[2]>numbers[3]& numbers[3]> numbers[4]){
         System.out.println("Decreasing sequence.");  
         verdad= true;
       }
       else if (numbers[0]== numbers[1]& numbers[1]== numbers[2]& numbers[2]==numbers[3]& numbers[3]== numbers[4]){
        System.out.println("All numbers are equal.");
        verdad= true;
       }
       else  if (verdad == false) {
           System.out.println("Unordered sequence.");
       }
    }
}
