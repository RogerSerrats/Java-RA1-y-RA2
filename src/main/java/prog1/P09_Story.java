package main.java.prog1;

import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Reading strings</strong><br/>
 *   Program execution waits for input <br/>
 *   <img src="../../../../javadoc/resources/P09_Story.png"/>
 * </div>
 */
public class P09_Story {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String palabra;
        String trabajo;
        System.out.println("I will tell you a story, but I need some information first.\nWhat is the main character called?");
        palabra= scanner.nextLine();
        System.out.println("What is their job?");
        trabajo= scanner.nextLine();
        System.out.println("Here is the story:\nOnce upon a time there was " + palabra + ", who was " + trabajo + ".\nOn the way to work, " + palabra + " reflected on life.\nPerhaps "+ palabra +" will not be " + trabajo + " forever.");
        
    }
}
