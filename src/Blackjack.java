
import java.util.ArrayList;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;
import java.util.Random;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author rugi2
 */
public class Blackjack {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int Pmaquina=0;
        int Pjugador=0;
        boolean otraPartida = true;
        int opc;
      
      do{
          System.out.println();
            System.out.println("--------------------------------");
            System.out.println("1. Cartas jugador");
            Pjugador=Cjugador(Pjugador);
            System.out.println("2. Cartas maquina");
            Pmaquina=Cmaquina(Pmaquina);
            System.out.println("3. Resultado de la partida");
            Ganador(Pjugador,Pmaquina);
            System.out.println("4. Otra partida");
            otraPartida= Otra(otraPartida);
            System.out.println("--------------------------------");
            
            
          
      }while(otraPartida==true); 
    }
    
    
    
     public static int Cjugador(int Pjugador) {
     Random random = new Random();
     Scanner scanner = new Scanner(System.in);
     System.out.println("Robando primera carta");
     Pjugador= random.nextInt(1,10);
     
    
     for(int i=0;i<1000000000;i++){
     if(Pjugador>21){
         System.out.println("Vaya has superado el 21 has perdido");
         break;
     }
     System.out.println("Tu valor actual es " + Pjugador + " Robas otra carta o te plantas?");
     System.out.println("Para robar pulse 1, Para plantarse pulse 0");
     
     int opcion = scanner.nextInt();
     if(opcion<0|opcion>1){
         System.out.println("Esa no es una opcion valida introduzca 0 o 1");
     }
     if(opcion==1){
     int carta = random.nextInt(1,10);
     Pjugador=Pjugador + carta;
     System.out.println("ha robado un " + carta);
     }
     if(opcion==0){
         
     
     System.out.println("Perfecto su valor final es " + Pjugador);
     break;
     }
     }
     return Pjugador;
     }
     
     public static int Cmaquina(int Pmaquina) {
     Random random = new Random();
     System.out.println("Turno de la maquina");
     Pmaquina= random.nextInt(1,10);
     while(Pmaquina<16){
     System.out.println("Puntuacion de la maquina " + Pmaquina);
     int carta = random.nextInt(1,10); 
     Pmaquina= Pmaquina + carta;
     System.out.println("La maquina ha robado un " + carta);
     }
     if(Pmaquina>21){
         System.out.println("Vaya la maquina se ha pasado y ha perdido");
     }
     else{
         System.out.println("El valor final de la maquina es " + Pmaquina);
     }
     return Pmaquina;
     }
     
     public static void Ganador(int Pjugador, int Pmaquina) {
     System.out.println("Ya tenemos las cartas es hora de ver quien es el ganador");
     if(Pjugador>21&Pmaquina>21){
     System.out.println("Vaya los dos os habeis pasado me temo que no hay ganador esta vez");
     }
     else if(Pjugador> 21 & Pmaquina<=21){
         System.out.println("El ganador es la maquina lo siento amigo te has pasado");
     }
     else if(Pjugador<= 21 & Pmaquina>21){
         System.out.println("Felicidades has ganado la maquina no ha hecho bien sus calculos");
     }
     else if(Pjugador<=21 & Pmaquina<= 21){
     if(Pjugador>Pmaquina){
         System.out.println("El ganador es el jugador felicidades");
     }
     else if(Pjugador<Pmaquina){
         System.out.println("El ganador es la maquina mejor suerte la proxima vez");
     }
     else if(Pjugador==Pmaquina){
         System.out.println("Parece que tenemos un empate habra que decidirlo en otra partida");
     }
     }
     }
      public static boolean Otra(boolean otraPartida) {
      Scanner scanner = new Scanner(System.in);
      System.out.println("Ha acabado la partida quieres jugar otra?");
      System.out.println("Si quieres jugar otra pulsa 1 si no pulsa 0");
      int opcion= scanner.nextInt();
      while(true){
      if(opcion<0|opcion>1){
         System.out.println("Esa no es una opcion valida introduzca 0 o 1");
        }
      else if(opcion==1){
       System.out.println("Bien pues empezemos con otra partida");
       otraPartida=true;
       break;
      }
      else if(opcion==0){
       System.out.println("De acuerdo finalizando programa");
       otraPartida=false;
       break;
      }
      }
      return otraPartida;
      }
    
}
