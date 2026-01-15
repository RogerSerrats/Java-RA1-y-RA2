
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
public class Blackjack2J {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int Pmaquina=0;
        int Pjugador=0;
        boolean otraPartida = true;
        int opc;
      System.out.println("Introduzca el nombre del jugador 1");
      String J1= scanner.nextLine();
      System.out.println("Introduzca el nombre del jugador 2");
      String J2= scanner.nextLine();
      do{
          System.out.println();
            System.out.println("--------------------------------");
            System.out.println("1. Cartas de " + J1);
            Pjugador=Cjugador(Pjugador,J1);
            System.out.println("2. Cartas de " + J2);
            Pmaquina=Cmaquina(Pmaquina,J2);
            System.out.println("3. Resultado de la partida");
            Ganador(Pjugador,Pmaquina,J1,J2);
            System.out.println("4. Otra partida");
            otraPartida= Otra(otraPartida);
            System.out.println("--------------------------------");
            
            
          
      }while(otraPartida==true); 
    }
    
    
    
     public static int Cjugador(int Pjugador, String J1) {
     Random random = new Random();
     Scanner scanner = new Scanner(System.in);
     System.out.println("Turno de " + J1);
     System.out.println("Robando primera carta");
     Pjugador= random.nextInt(1,10);
     
    
     for(int i=0;i<1000000000;i++){
     if(Pjugador>21){
         System.out.println("Vaya " + J1 + " has superado el 21 has perdido");
         break;
     }
     System.out.println(J1 + " Tu valor actual es " + Pjugador + " Robas otra carta o te plantas?");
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
         
     
     System.out.println("Perfecto " + J1 + " tu valor final es " + Pjugador);
     break;
     }
     }
     return Pjugador;
     }
     
     public static int Cmaquina(int Pmaquina,String J2) {
     Random random = new Random();
     Scanner scanner = new Scanner(System.in);
     System.out.println("Turno de " + J2);
     System.out.println("Robando primera carta");
     Pmaquina= random.nextInt(1,10);
     
    
     for(int i=0;i<1000000000;i++){
     if(Pmaquina>21){
         System.out.println("Vaya " + J2 + " has superado el 21 has perdido");
         break;
     }
     System.out.println(J2 + " Tu valor actual es " + Pmaquina + " Robas otra carta o te plantas?");
     System.out.println("Para robar pulse 1, Para plantarse pulse 0");
     
     int opcion = scanner.nextInt();
     if(opcion<0|opcion>1){
         System.out.println("Esa no es una opcion valida introduzca 0 o 1");
     }
     if(opcion==1){
     int carta = random.nextInt(1,10);
     Pmaquina=Pmaquina + carta;
     System.out.println("ha robado un " + carta);
     }
     if(opcion==0){
         
     
     System.out.println("Perfecto " + J2 +" su valor final es " + Pmaquina);
     break;
     }
     }
     return Pmaquina;
     }
     
     public static void Ganador(int Pjugador, int Pmaquina, String J1 , String J2) {
     System.out.println("Ya tenemos las cartas es hora de ver quien es el ganador");
     if(Pjugador>21&Pmaquina>21){
     System.out.println("Vaya los dos os habeis pasado me temo que no hay ganador esta vez");
     }
     else if(Pjugador> 21 & Pmaquina<=21){
         System.out.println("El ganador es "+J2+" lo siento "+J1+" te has pasado");
     }
     else if(Pjugador<= 21 & Pmaquina>21){
         System.out.println("Felicidades " + J1 + " has ganado " + J2 + " no ha hecho bien sus calculos");
     }
     else if(Pjugador<=21 & Pmaquina<= 21){
     if(Pjugador>Pmaquina){
         System.out.println("El ganador es "+J1+" felicidades en cuanto a ti " + J2 +"lo siento ya ganaras la proxima");
     }
     else if(Pjugador<Pmaquina){
         System.out.println("El ganador es "+J2+", "+J1+" mejor suerte la proxima vez");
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
