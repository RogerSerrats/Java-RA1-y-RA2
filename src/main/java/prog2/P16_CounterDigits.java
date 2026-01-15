package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, logical operator <hr/><br/>
 * <img src="../../../../javadoc/resources/P16_CounterDigits.png">
 */
public class P16_CounterDigits {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
       System.out.println("Enter a number between 0 and 99,999");
       int regalo = scanner .nextInt();
       if (regalo >= 0 & regalo < 10){   
       System.out.println("It has 1 digit.");
       }
       
       if (regalo >= 10 & regalo < 100){   
       System.out.println("It has 2 digits.");
       }
       
       if (regalo >= 100 & regalo < 1000){   
       System.out.println("It has 3 digits.");
       }
       
       if (regalo >= 1000 & regalo < 10000){   
       System.out.println("It has 4 digits.");
       }
       
       if (regalo >= 10000 & regalo < 100000){   
       System.out.println("It has 5 digits.");
       }
       
       if (regalo < 0 | regalo >= 100000){   
       System.out.println("Number out of range.");
       }
        
    }
}
