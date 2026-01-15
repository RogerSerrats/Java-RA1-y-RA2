package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, else command <hr/><br/>
 * <img src="../../../../javadoc/resources/P08_AbsoluteValue.png">
 */
public class P08_AbsoluteValue {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
     int numero = scanner.nextInt();
     
     if (numero< 0){
     int numero2 = numero * -1;
     System.out.println(numero2);
     }
     else{
     System.out.println(numero);
     }
    
       
    }
}
