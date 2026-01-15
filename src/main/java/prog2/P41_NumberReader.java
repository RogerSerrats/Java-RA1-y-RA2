package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> array, get and set values
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P41_NumberReader.png">
 */
public class P41_NumberReader {
    public static void main(String[] args) {
        int[] numbers = new int[5];
        Scanner scanner = new Scanner(System.in);

        int cuenta = 0;
        int n =0;
        while (cuenta <5){
        System.out.println("Enter a number: ");
        numbers[n] = scanner.nextInt();
        n++;
        cuenta++;
    }
     System.out.println("The numbers are: ");
     System.out.println(numbers[0]);
     System.out.println(numbers[1]);
     System.out.println(numbers[2]);
     System.out.println(numbers[3]);
     System.out.println(numbers[4]);
    }
}
