package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, for loops
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P34_SumOfASequenceTheSequel.png">
 */
public class P34_SumOfASequenceTheSequel {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
       System.out.print("First number? ");
       int numero = scanner.nextInt();
       System.out.print("Second number number? ");
       int numero2 = scanner.nextInt();
        int cuenta = numero;
        int suma = 0;
        while (cuenta <= numero2){
        suma = suma + cuenta; 
        cuenta++;
        }
       System.out.println("The sum is " + suma);
        
    }
}
