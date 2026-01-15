package main.java.prog2;

import java.util.Scanner;
/**
 * <b>Content</b> array, get and set values
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P43_ReaderNumberStats.png">
 */
public class P43_ReaderNumberStats {
    public static void main(String[] args) {
        int[] numbers = new int[5];
        Scanner scanner = new Scanner(System.in);
        int numero = 0;
        int cuenta = 0;
        int n =0;
        int pares =0;
        int cuentap = 0;
        int cuentai = 0;
        int cuenta0 = 0;
        int impares=0;
        while (cuenta <5){
        System.out.println("Enter a number: ");
        numero = scanner.nextInt();
        numbers[n] = numero;
        if (numero > 0){
         pares= pares + numero;
         cuentap++;
        }
        else if (numero  < 0){
         impares = impares + numero;   
         cuentai++;
        }  
        else if (numero == 0){
         cuenta0++;   
        }
        n++;
        cuenta++;
    }
       double mediap = pares / cuentap;
       double mediai = impares / cuentai;
       
       System.out.println("Average of positive numbers: " + mediap);
       System.out.println("Average of negative numbers: " + mediai);
       System.out.println("Count of zeros: " + cuenta0);
    }
}
