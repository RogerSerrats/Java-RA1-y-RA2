package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> array, searching values
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P46_IndexWasNotFound.png">
 */
public class P46_IndexWasNotFound {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] array = new int[10];
        array[0] = 6;
        array[1] = 2;
        array[2] = 8;
        array[3] = 1;
        array[4] = 3;
        array[5] = 0;
        array[6] = 9;
        array[7] = 7;
        int n=0;
        boolean verdad = true;
        System.out.print("Search for? ");
        int numero = scanner.nextInt();
        if (numero == 6 | numero == 2 |numero == 8|numero == 1|numero == 3|numero == 0|numero == 9|numero == 7){
        while (true){
        verdad = numero == array[n];
        if (verdad ==true){
        System.out.println(numero +" is at index "
                + "" + n + ".");
        break;
        }
        else if (verdad == false){
        n++;   
        }
        }
        }
        else{
        System.out.println(numero + " was not found.");
        }
        
        
    }

}
