
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author rugi2
 */
public class EjercicioRa2_2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);
      int cuenta= 0 ;
        
        
        
      int lista[] = new int [4];
      
      int opc;
      horazero(lista);
      do{
          
         Printeodehoras(lista); 
          System.out.println();
            System.out.println("--------------------------------");
            System.out.println("1. Adelantar hora");
            System.out.println("2. Retrasar hora");
            System.out.println("3. Adelantar minuto");
            System.out.println("4. Retrasar minuto");
            System.out.println("0. Salir ");
            System.out.println("--------------------------------");
            System.out.print("Elija una opcion ");
            
          opc = scanner.nextInt();
          switch(opc)
          {
              
              case 1:
           
                  sumarhora(lista);
                   break;
                  
              case 2: 
                  restarhora(lista);
                  break;
              case 3:
                  sumaminuto(lista);
                  break;
              case 4:
                  restaminuto(lista);
                  break;
          }
      
      }while(opc != 0);
    }
    public static void horamaxima(int[] lista) {
       //Ponemos las horas a 0 cuando a causa de sumar horas o minutos estos superan las 23.59
       lista[0]=0;
       lista[1]=0;
    }
    public static void horaminima(int[] lista) {
       //Ponemos las horas a 23 cuando a causa de restar horas o minutos estos son inferiores a 00.00
       lista[0]=2;
       lista[1]=3;
    }
    public static void Printeodehoras(int[] lista) {
       //Escribimos la hora
       System.out.print("La hora es: "+ lista[0]);
       System.out.print(lista[1] + "." + lista[2]);
       System.out.print(lista[3]);
    }
    public static void horamayor(int[] lista) {
        //Cuando los minutos superan los 59 ponemos los minutos a zero y sumamos una hora
        lista[2]=0;
        lista[3]=0;
        lista[1]++;
        //Aplicamos las condiciones de hora maxima por si esta supera el limite ya sea de decenas o de dias
       if(lista[1]>=10){
           lista[1]=0;
           lista[0]++;
       }
       if(lista[0]==2 && lista[1]==4){
           horamaxima(lista);
       }
    }
    public static void horamenor (int[] lista) {
       //Cuando los minutos son menores que 0 los ponemos a 59 y restamos una hora
       lista[2]=5;
       lista[3]=9;
       lista[1]--;
       //Aplicamos las condiciones de hora minima por si se queda inferior al limite
       if(lista[1]<0&& lista[0]>0){
           
           lista[1]=9;
           lista[0]--;
       }
       if(lista[0]==0 && lista[1]<0){
           horaminima(lista);
       }
       
    }
    
    
    
    
    
    
    
    public static void horazero (int[] lista) {
       //iniciamos el reloj poniendo el reloj a 0
        System.out.println("Reloj iniciado");
       Arrays.fill(lista,0);
       
    }
    public static void sumarhora (int[] lista) {
       //Sumamos una hora
        System.out.println("Sumando hora");
       lista[1]++;
       //Si las horas superan las 10 añadimos una a las decenas y ponemos las unidades a 0
       if(lista[1]>=10){
           lista[1]=0;
           lista[0]++;
       }
       //En caso de que las horas sean 24 aplicamos la horamaxima por lo que la dejamos a 00
       if(lista[0]==2 && lista[1]==4){
           horamaxima(lista);
       }
       
    }
    public static void restarhora (int[] lista) {
       //Restamos una hora
       System.out.println("Restando hora");
       lista[1]--;
       // En caso de que las unidades de hora sean menores que 0 las ponemos a 9 y le restamos 1 a las decenas
       if(lista[1]<0&& lista[0]>0){
           lista[1]=9;
           lista[0]--;
       }
       //Si la hora es 00 y restamos una la ponemos a 23
       if(lista[0]==0 && lista[1]<0){
           horaminima(lista);
       }
       
    }
    public static void sumaminuto (int[] lista) {
       // Sumamos minuto
        System.out.println("Sumando minuto");
       lista[3]++;
       // Si las unidades son 10 sumamos una decena y las ponemos a 0
       if(lista[3]>=10){
           lista[3]=0;
           lista[2]++;
       }
       //Si las decenas son 6 ponemos los minutos a 00 y sumamos una hora
       if(lista[2]==6){
           horamayor(lista);
       }
      
    }
    public static void restaminuto (int[] lista) {
        // Restamos hora
        System.out.println("Restando minuto");
       lista[3]--;
  
       //Si las decenas son mayores que 0 y los minutos menores restamos una decena y ponemos uniades a 9
       if(lista[3]<0&& lista[2]>0){
           lista[3]=9;
           lista[2]--;
       }
       //Si los minutos son menores a 00 restamos una hora y ponemos a 59
       if(lista[2]==0 && lista[3]<0){
           horamenor(lista);
       }
       
    }
    
}
