package main.java.prog2;

/**
 * <b>Content</b> flow control, for nested loops
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P37_MultiplicationTables.png">
 */
public class P37_MultiplicationTables {

    public static void main(String[] args) {
    int cuenta =1; 
    int tabla =1;
    while (tabla < 11){
    System.out.println("Multiplication table of " + tabla);
    while (true){
    System.out.println(tabla + " x " + cuenta + " = " + (tabla*cuenta));
    cuenta++;
    if (cuenta == 11){
        tabla++;
        cuenta = 0;
        break;
    }
    }
        
        
    }
    

    }
    }