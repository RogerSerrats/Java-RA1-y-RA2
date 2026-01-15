package main.java.prog2;

/**
 * <b>Content</b> array, iterate on elements
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P47_SumOfArray.png">
 */
public class P47_SumOfArray {

    public static void main(String[] args) {
        int array[] = {4, 4, 4, 4};
        int resultado = sumOfNumbersInArray(array);
        System.out.println(resultado);
    }

    public static int sumOfNumbersInArray(int[] array) {
        int suma = 0;
        for (int i = 0; i < array.length; i++) {
            suma = suma + array[i];
            
        }
        return suma;
    }
}
