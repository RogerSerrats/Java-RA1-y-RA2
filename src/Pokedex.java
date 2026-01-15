/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import java.util.ArrayList;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;
/**
 *
 * @author rugi2
 */
public class Pokedex {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    
      Scanner scanner = new Scanner(System.in);
      int cuentadef= 0 ;
      int cuentadef2= 0;
      String pokdef[]= new String [5];
      pokdef[0]= "Greninja";
      pokdef[1]= "Haxorus";
      pokdef[2]= "Sceptile";
      pokdef[3]= "Golisopod";
      pokdef[4]= "Szicor";
      boolean nuevo =true ;
        
        
      ArrayList<String> lista = new ArrayList<String>();
      
      int opc;
      
      do{
          
          
          System.out.println();
            System.out.println("--------------------------------");
            System.out.println("1. Rellenar Pokedex");
            System.out.println("2. Anyadir Pokemon");
            System.out.println("3. Anyadir Pokemon a posicion");
            System.out.println("4. Liberar Pokemon");
            System.out.println("5. Liberar Pokemon a posicion");
            System.out.println("6. Buscar Pokemon");
            System.out.println("7. Mostrar lista de pokemon");
            System.out.println("8. Buscar Pokemon en posicion");
            System.out.println("9. Contar Pokemon");
            System.out.println("10. Hackear Pokedex");
            System.out.println("11. Borrar Pokedex");
            System.out.println("0. Salir ");
            System.out.println("--------------------------------");
            System.out.print("Elija una opcion ");
            
          opc = scanner.nextInt();
          switch(opc)
          {
              
              case 1:
           
                  Defecto(lista,pokdef,nuevo,cuentadef,cuentadef2);
                   break;
                  
              case 2: 
                  Añadir(lista,pokdef,nuevo,cuentadef);
                  break;
              case 3:
                  Añadirpos(lista,pokdef,nuevo,cuentadef);
                  break;
              case 4:
                  Borrar(lista,pokdef,nuevo,cuentadef);
                  break;
              case 5:
                  Borrarpos(lista,pokdef,nuevo,cuentadef);
                  break;
               case 6:
                    Buscar(lista,pokdef,nuevo,cuentadef);
                    break;
                    case 7:
                    Mostrar(lista,pokdef,nuevo,cuentadef);
                    break;
                    case 8:
                    Mostrarpos(lista,pokdef,nuevo,cuentadef);
                    break;
                    case 9:
                    Cuenta(lista,pokdef,nuevo,cuentadef);
                    break;
                    case 10:
                    Hack(lista,pokdef,nuevo,cuentadef);
                    break;
                    case 11:
                    Borrartodo(lista,pokdef,nuevo,cuentadef);
                    break;
          }
      
      }while(opc != 0);
    }
    


    



    
    
    
    
    
    
    
    
    
    
    
    public static void Defecto (ArrayList lista, String[] pokdef,boolean nuevo,int cuentadef ,int cuentadef2) {
    for(int i=0;i<pokdef.length;i++){
     
      for(int y=0;y<pokdef.length;y++){
      if(y== lista.size()){
          nuevo=true;
          break;
      }
      if(pokdef[i].equals(lista.get(y))){
          nuevo=false;
          break;
      }
     }
     if(nuevo==true){
        lista.add(pokdef[i]);
        cuentadef++;
        
     }
     
     
    }
    
    System.out.println("Pokemons anyadidos ");
    for(int f = (lista.size()-cuentadef);f<lista.size();f++){
    
    System.out.print(lista.get(f)+" ");
           
    }
    System.out.println();
    System.out.println("Se han anyadido " + cuentadef + " pokemons");
     }
    
 public static void Añadir (ArrayList lista, String[] pokdef,boolean nuevo,int cuentadef) {   
   Scanner scanner = new Scanner(System.in);
   System.out.println("Introduzca su pokemon");
   String pokemon = scanner.nextLine();
   for(int i=0; i<lista.size();i++){
    if(lista.isEmpty()){
          nuevo = true;
          break;
    }
       if(pokemon.equals(lista.get(i))){
          nuevo= false;
          break;
      }   
   }
   if(nuevo==true){
        lista.add(pokemon);
        System.out.println("Se ha agregado " + pokemon + " a la pokedex");
    }
   else{
    System.out.println("Este pokemon ya esta registrado");   
   }
 }
public static void Añadirpos (ArrayList lista, String[] pokdef,boolean nuevo,int cuentadef) {
Scanner scanner = new Scanner(System.in);
   System.out.println("Introduzca su pokemon");
   String pokemon = scanner.nextLine();
   System.out.println("Introduzca su posición");
   scanner = new Scanner(System.in);
   int posicion = scanner.nextInt();
   if(posicion > (lista.size()-1)){
   System.out.println("Esa posición no exite introduzca un valor entre el 0 y el " + (lista.size()-1));    
   }
   else{
   for(int i=0; i<lista.size();i++){
    if(lista.isEmpty()){
          nuevo = true;
          break;
    }
       if(pokemon.equals(lista.get(i))){
          nuevo= false;
          break;
      }   
   }
   if(nuevo==true){
        lista.add(posicion, pokemon);
        System.out.println("Se ha agregado " + pokemon + " a la posicion " + posicion +" de la pokedex");
    }
   else{
    System.out.println("Este pokemon ya esta registrado");   
   }
   }

}

public static void Borrar (ArrayList lista, String[] pokdef,boolean nuevo,int cuentadef) {   
   Scanner scanner = new Scanner(System.in);
   System.out.println("Introduzca su pokemon para borrar");
   String pokemon = scanner.nextLine();
   for(int i=0; i<lista.size();i++){
    if(lista.isEmpty()){
          nuevo = true;
          break;
    }
       if(pokemon.equals(lista.get(i))){    
           cuentadef=i;
          nuevo= false;
          break;
      }   
   }
   if(nuevo==false){
        lista.remove(cuentadef);
        System.out.println("El pokemon " + pokemon + " se ha borrado");
    }
   else{
    System.out.println("Este pokemon no existe");   
   }
 }
public static void Borrarpos (ArrayList lista, String[] pokdef,boolean nuevo,int cuentadef) {
Scanner scanner = new Scanner(System.in);
   System.out.println("Introduzca su posicion");
   scanner = new Scanner(System.in);
   int posicion = scanner.nextInt();
   if(posicion > (lista.size()-1)){
   System.out.println("Esa posición no exite introduzca un valor entre el 0 y el " + (lista.size()-1));    
   }
   else{
   System.out.println("Se ha borrado el pokemon " + lista.get(posicion)+ " de la posicion "+ posicion);
   lista.remove(posicion);
   
   }


}

public static void Buscar (ArrayList lista, String[] pokdef,boolean nuevo,int cuentadef) {
Scanner scanner = new Scanner(System.in);
   System.out.println("Introduzca su pokemon");
   String pokemon = scanner.nextLine();
   for(int i=0; i<lista.size();i++){
    if(lista.isEmpty()){
          nuevo = true;
          break;
    }
       if(pokemon.equals(lista.get(i))){
          nuevo= false;
          cuentadef=i;
          break;
      }   
   }
   if(nuevo==false){
        
        System.out.println("Se ha encontrado el pokemon " + pokemon + " en la posicion " + cuentadef);
    }
   else{
    System.out.println("Este pokemon no existe");   
   }


}
public static void Mostrar (ArrayList lista, String[] pokdef,boolean nuevo,int cuentadef) {
Scanner scanner = new Scanner(System.in);
  System.out.println("Pokemons registrados:");
  for(int i=0; i<lista.size();i++){
   System.out.println("- "+ lista.get(i));
  } 


}
public static void Mostrarpos (ArrayList lista, String[] pokdef,boolean nuevo,int cuentadef) {
Scanner scanner = new Scanner(System.in);
   System.out.println("Introduzca su posicion");
   scanner = new Scanner(System.in);
   int posicion = scanner.nextInt();
   if(posicion > (lista.size()-1)){
   System.out.println("Esa posicion no exite introduzca un valor entre el 0 y el " + (lista.size()-1));    
   }
   else{
    System.out.println("En la posicion " + posicion + " hay el pokemon "+ lista.get(posicion));   
   
   } 


}
public static void Cuenta (ArrayList lista, String[] pokdef,boolean nuevo,int cuentadef) {
System.out.println("Actualmente hay " + lista.size() + " pokemons registrados en la pokedex");


}
public static void Hack (ArrayList lista, String[] pokdef,boolean nuevo,int cuentadef) {
System.out.println("Hackeando pokedex");
cuentadef=0;
lista.clear();
while (cuentadef<100){
lista.add("Ditto");
cuentadef++;
}
System.out.println("Su pokedex se ha hackeado");
}
public static void Borrartodo (ArrayList lista, String[] pokdef,boolean nuevo,int cuentadef) {
System.out.println("Borrando pokedex");
lista.clear();
System.out.println("Su pokedex se ha borrado");


}


}










 

   
    








