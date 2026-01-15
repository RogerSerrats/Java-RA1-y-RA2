package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> array, get and set values
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P45_Swap.png">
 */
public class P45_Swap {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = {1,3,5,7,9};
        int numero1=0;
        int numero2=0;
        
        System.out.println(numbers[0] + "," + numbers[1] + "," + numbers[2] + "," + numbers[3] + "," + numbers[4]+",");
        
        System.out.println("Enter the first number: ");
        numero1=scanner.nextInt();
        System.out.println("Enter the second number: ");
        numero2=scanner.nextInt();
        int comodin = numbers [numero1];
        numbers[numero1]= numbers [numero2];
        numbers [numero2]= comodin;
         System.out.println(numbers[0] + "," + numbers[1] + "," + numbers[2] + "," + numbers[3] + "," + numbers[4]+",");
    }

}
