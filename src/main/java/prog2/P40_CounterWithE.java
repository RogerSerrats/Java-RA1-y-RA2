package main.java.prog2;

/**
 * <b>Content</b> flow control, for nested loops
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P40_CounterWithE.png">
 */
public class P40_CounterWithE {

    public static void main(String[] args) {
        int numero = 0;
        int numero2 = 0;
        int numero3 = 0;
        int numero4 = 0;
        while (numero < 10) {

            if (numero == 3) {
                System.out.print(numero4);
                System.out.print(numero3);
                System.out.print(numero2);
                System.out.println("E");
                numero++;

            }
            if (numero2 == 3) {
                System.out.print(numero4);
                System.out.print(numero3);
                System.out.print("E");
                System.out.println(numero);
                numero++;
            }
            if (numero2 == 3 & numero == 3) {
                System.out.print(numero4);
                System.out.print(numero3);
                System.out.print("E");
                System.out.println("E");
                numero++;
            }
            if (numero3 == 3) {
                System.out.print(numero4);
                System.out.print("E");
                System.out.print(numero2);
                System.out.println(numero);
                numero++;
            }
            if (numero3 == 3 & numero == 3) {
                System.out.print(numero4);
                System.out.print("E");
                System.out.print(numero2);
                System.out.println("E");
                numero++;
            }
            if (numero3 == 3 & numero2 == 3) {
                System.out.print(numero4);
                System.out.print("E");
                System.out.print("E");
                System.out.println(numero);
                numero++;
            }
            if (numero3 == 3 & numero == 3 & numero2 == 3) {
                System.out.print(numero4);
                System.out.print("E");
                System.out.print("E");
                System.out.println("E");
                numero++;
            }
            if (numero4 == 3) {
                System.out.print("E");
                System.out.print(numero3);
                System.out.print(numero2);
                System.out.println(numero);
                numero++;
            }
            if (numero3 == 3 & numero == 3) {
                System.out.print(numero4);
                System.out.print("E");
                System.out.print(numero2);
                System.out.println("E");
                numero++;
            }
            if (numero3 == 4 & numero2 == 3) {
                System.out.print("E");
                System.out.print(numero3);
                System.out.print("E");
                System.out.println(numero);
                numero++;
            }
            if (numero4 == 3 & numero3 == 3) {
                System.out.print("E");
                System.out.print("E");
                System.out.print(numero2);
                System.out.println(numero);
                numero++;
            }
            if (numero4 == 3 & numero2 == 3 & numero == 3) {
                System.out.print("E");
                System.out.print(numero3);
                System.out.print("E");
                System.out.println("E");
                numero++;
            }
            if (numero4 == 3 & numero3 == 3 & numero == 3) {
                System.out.print("E");
                System.out.print("E");
                System.out.print(numero2);
                System.out.println("E");
                numero++;
            }
            if (numero4 == 3 & numero3 == 3 & numero2 == 3) {
                System.out.print("E");
                System.out.print("E");
                System.out.print("E");
                System.out.println(numero);
                numero++;
            }
            if (numero4 == 3 & numero2 == 3 & numero == 3 & numero3 == 3) {
                System.out.print("E");
                System.out.print("E");
                System.out.print("E");
                System.out.println("E");
                numero++;
            }

            if (numero != 3 & numero2 != 3 & numero3 != 3 & numero4 != 3) {
                System.out.print(numero4);
                System.out.print(numero3);
                System.out.print(numero2);
                System.out.println(numero);
                numero++;

            }

            if (numero > 9) {
                numero2++;
                numero = 0;
            }
            if (numero2 > 9) {
                numero3++;
                numero = 0;
                numero2 = 0;
            }
            if (numero3 > 9) {
                numero4++;
                numero = 0;
                numero2 = 0;
                numero3 = 0;
            }
            if (numero4 > 9) {
                break;
            }
        }
    }
}
