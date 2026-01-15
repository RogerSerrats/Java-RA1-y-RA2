package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, logical operator <hr/><br/>
 * <img src="../../../../javadoc/resources/P15_GiftTax.png">
 */
public class P15_GiftTax {
   
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
      
       System.out.println("Value of the gift");
       int regalo = scan.nextInt();
       
       double numero1 = 100 + (regalo - 5000) * 0.08;
       double numero2 = 1700 + (regalo - 25000) * 0.1;
       double numero3 = 4700 + (regalo - 55000) * 0.12;
       double numero4 = 22100 + (regalo - 200000) * 0.15;
       double numero5 = 142100 + (regalo - 1000000) * 0.17;
       if (regalo < 5000){
           System.out.println("No tax!");
       }
       if (regalo >= 5000 & regalo < 25000){   
       System.out.println("Tax: " + numero1);
       }
       
       if (regalo >= 25000 & regalo < 55000){   
       System.out.println("Tax: " + numero2);
       }
       
       if (regalo >= 55000 & regalo < 200000){   
       System.out.println("Tax: " + numero3);
       }
       
       if (regalo >= 200000 & regalo < 1000000){   
       System.out.println("Tax: " + numero4);
       }
       
       if (regalo >= 1000000){   
       System.out.println("Tax: " + numero5);
       }
    
    
    
 }
}
