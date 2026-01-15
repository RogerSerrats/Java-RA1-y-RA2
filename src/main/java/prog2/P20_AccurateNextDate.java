package main.java.prog2;

import java.time.Year;
import java.util.Scanner;

/**
 * <b>Content</b> flow control, date logic with Year class <hr/><br/>
 * <img src="../../../../javadoc/resources/P20_AccurateNextDate.png">
 */
public class P20_AccurateNextDate {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
     System.out.println("Enter day:");
       int dias = scanner.nextInt();
       System.out.println("Enter moth:");
       int meses = scanner.nextInt();
       System.out.println("Enter year:");
       int años = scanner.nextInt();
       dias ++;
       boolean bisi = Year.isLeap(años);
       if ((meses == 1 |meses == 3 |meses == 5 |meses == 7 |meses == 8 |meses == 10 |meses == 12) & dias >= 31){
        dias = 1; 
        meses ++;
       }
       if ((meses == 4 |meses == 6 |meses == 11 |meses == 9) & dias >= 30){
        dias = 1; 
        meses ++;
       }
       if ((meses == 2 & bisi == true)& dias >= 29){
        dias = 1; 
        meses ++;
        
          }
       if ((meses == 2 & bisi == false)& dias >= 28){
        dias = 1; 
        meses ++;
       }
       if (meses >= 12){
         años ++;
         meses = 1;
       }
       if (años <=0){
           años = 1;
       } 
      
       System.out.println(dias + "/" + meses + "/" + años);
       
    } 
        
       
}
