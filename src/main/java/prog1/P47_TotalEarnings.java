package main.java.prog1;

import java.util.Locale;

/**
 * <div class="block">
 * <strong>Business logic</strong><br/>
 * Program to calculate data<br/>
 * <img src="../../../../javadoc/resources/P47_TotalEarnings.png"/>
 * </div>
 */
public class P47_TotalEarnings {

    public static void main(String[] args) {

        int salario = 2500;
        int ventas = 40000;
        int porcentaje = 7;
        int salud = 300;
        double division = ventas/100;
        double multi = division * porcentaje;
        double suma1 = salario + multi;
        double suma2 = suma1 + salud;
        System.out.print(String.format(Locale.US ,"Total earnings: %.2f",suma2));  
        System.out.println("$");
        
        
    }
}
