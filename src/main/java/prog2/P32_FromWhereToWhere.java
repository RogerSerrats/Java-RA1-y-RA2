package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> flow control, for loops
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P32_FromWhereToWhere.png">
 */
public class P32_FromWhereToWhere {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Where to? ");
        int maximo = scanner.nextInt();
        System.out.println("Where from? ");
        int minimo = scanner.nextInt();
        while(minimo <= maximo){
            if (minimo> maximo) {
                break;
            }
            System.out.println(minimo);
            minimo ++;
        }
    }
}
