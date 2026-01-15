package main.java.prog1;
import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P32_Years2MonthsDays.png"/>
 * </div>
 */
public class P32_Years2MonthsDays {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int años = scanner.nextInt();
        int meses = (años * 12);
        int dias = (años * 360);
        System.out.println(años + " years = " + meses + " months = " + dias + " days");
        
        scanner.close();
    }
}
