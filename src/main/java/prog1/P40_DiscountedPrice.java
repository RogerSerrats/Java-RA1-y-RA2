package main.java.prog1;

import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators and Constants</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P40_DiscountedPrice.png"/>
 * </div>
 */
public class P40_DiscountedPrice {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean carnet = scanner.nextBoolean();
        boolean dia = scanner.nextBoolean();
        boolean aprovado = scanner.nextBoolean();
        
        boolean resultado = carnet == true | dia == true && aprovado == true;
        System.out.println(resultado);
    }
}
