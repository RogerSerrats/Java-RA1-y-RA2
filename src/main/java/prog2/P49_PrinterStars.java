package main.java.prog2;

/**
 * <b>Content</b> array, iterate on elements
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P49_PrinterStars.png">
 */
public class P49_PrinterStars {

    public static void main(String[] args) {
        // You can test the method here
        int[] array = {5, 1, 3, 4, 2};
        printArrayInStars(array);
    }

    public static void printArrayInStars(int[] array) {
       for (int i = 0; i < array.length; i++) {
           int numero = array[i];
           while (numero > 0) {
           System.out.print("*");
           numero--;
           }
        System.out.println();
        }
        
    }

}
