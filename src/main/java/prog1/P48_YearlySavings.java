package main.java.prog1;

import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Business logic with Math.round</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P48_YearlySavings.png"/>
 * </div>
 */
public class P48_YearlySavings {
    public static void main(String[] args) {
    	
    	int salario = 4200;
        int bonus = 1500;
        int veces = 4;
        int sus = 300;
        int space = 250;
        int meses = 12;
        int impuestos = 18;
        
        int total = salario * meses;
        int bonust = bonus * veces;
        int salariot= total + bonust;
        System.out.println("Gross income: " + salariot + "$");
        int fee = space * meses;
        int resta1 = salariot - fee;
        int compra = sus * meses;
        int resta2 = resta1 - compra;
        System.out.println("Net income before tax: " + resta2 + "$");
        double divi = resta2 / 100;
        double multi = divi * impuestos;
        double salariof = resta2 - multi;
        System.out.println("Final earnings after tax: " + (int)salariof + "$");
        
        
    }
}
