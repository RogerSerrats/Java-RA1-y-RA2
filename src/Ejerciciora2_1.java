/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import java.lang.reflect.Array;
import java.util.Scanner;
import java.util.Arrays;
/**
 *
 * @author rugi2
 */
public class Ejerciciora2_1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      int cuenta= 0 ;
        
        
        
      int lista[] = new int [10];
      Arrays.fill(lista,-1);
      int opc;
      
      do{
          System.out.println();
            System.out.println("--------------------------------");
            System.out.println("1. Apilar numero");
            System.out.println("2. Desapilar numero");
            System.out.println("3. Mostrar primer numero");
            System.out.println("4. Mostrar ultimo numero");
            System.out.println("0. Salir");
            System.out.println("--------------------------------");
            System.out.print("Elija una opcion ");
            
          opc = scanner.nextInt();
          switch(opc)
          {
              case 1:
                  if (cuenta >= 10){
                   System.out.println("pila llena");
                   break;
                  }
                  else{
                  apilar(lista,cuenta);
                  cuenta++;
                  break;
                  }
              case 2:
                  if (cuenta <= 0){
                   System.out.println("pila vacia");
                   break;
                  }
                  else{
                  desapilar(lista,cuenta);
                  cuenta--;
                  break;
                  }
              case 3: 
                  mostrarPrimero(lista,cuenta);
                  break;
              case 4:
                  mostrarUltimo(lista,cuenta);
                  break;
          }
      
      }while(opc != 0); 
      
    }
    public static void apilar (int[] lista, int cuenta) {
       Scanner scanner = new Scanner(System.in);
       System.out.println("introduzca el numero para apilar:");
       lista [cuenta] = scanner.nextInt();
       
                
    }
    public static void desapilar (int[] lista, int cuenta) {
       
       System.out.println("Desapilando numero");
       System.out.println("Se ha desapilado el numero " + lista [(cuenta - 1)] );
       lista [(cuenta - 1)] = -1;
       
                
    }
   public static void mostrarPrimero (int[] lista, int cuenta) {
       if (cuenta == 0){
        System.out.println("No hay numeros guardados");
       }
       else{
       int primero = lista [(cuenta - 1)];
       System.out.println(primero);    
       }
   }
   public static void mostrarUltimo (int[] lista, int cuenta) {
       int primero = lista [0];
       if (cuenta == 0){
        System.out.println("No hay numeros guardados");
       }
       else{
       System.out.println(primero);    
       }
   }
   
}
