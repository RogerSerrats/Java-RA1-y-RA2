package main.java.prog2;

import java.util.Locale;
import java.util.Scanner;

/**
 * <b>Content</b> flow control, for nested loops
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P38_AverageValues.png">
 */
public class P38_AverageValues {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int students = 3;
        int subjects = 4;
        double notas = 1;
        double alumnos = 1;
        double total = 0;
        double total2 = 0;
        double media = 0;
        while (alumnos < 4) {
            while (true) {
                System.out.println("Enter grade for Student " + (int) alumnos + ", Subject " + (int) notas + ":");
                total = scanner.nextInt();
                notas++;
                total2 = total2 + total;
                if (notas == 5) {
                    media = total2 / 4;
                    notas = 1;

                    break;
                }

            }
            System.out.printf(Locale.GERMAN, "Student " + (int) alumnos + " average: %.2f%n", media);
            media = 0;
            total = 0;
            total2 = 0;
            alumnos++;
        }   // Write your program here

    }
}
