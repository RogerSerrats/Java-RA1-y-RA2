package main.java.prog2;

import java.util.Scanner;

/**
 * <b>Content</b> array, multidimensional
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P50_LongJumpCompetition.png">
 */
public class P50_LongJumpCompetition {

    public static void main(String[] args) {
        final int MAX_PARTICIPANTS = 10;
        final int DORSAL = 0, BEST_MARK = 1;
        
        int[][] participants = new int[MAX_PARTICIPANTS][2];
        int[][] auxiliar1 = new int[MAX_PARTICIPANTS][2];
        int[][] auxiliar2 = new int[MAX_PARTICIPANTS][2];
        int count = 0;
        int option;

        Scanner scanner = new Scanner(System.in);

        do {
            System.out.println();
            System.out.println("--------------------------------");
            System.out.println("1. Register participant");
            System.out.println("2. Show list by dorsals");
            System.out.println("3. Show list by best mark");
            System.out.println("4. Exit");
            System.out.println("--------------------------------");
            System.out.print("Please enter an option: ");
            option = scanner.nextInt();

            switch (option) {
                case 1:
                    if (count == MAX_PARTICIPANTS) {
                        System.out.println("List is full.");
                    } else {
                        count = addParticipant(participants, count, scanner, DORSAL, BEST_MARK);
                    }
                    break;

                case 2:
                    sortBydorsal(participants, count, DORSAL, auxiliar1);
                    System.out.println("LIST BY DORSAL:");
                    printParticipants(participants, auxiliar1, auxiliar2, count);
                    break;

                case 3:
                    sortBymarca(participants, count, BEST_MARK, auxiliar2);
                    System.out.println("LIST BY BEST MARK:");
                    printParticipants(participants, auxiliar1, auxiliar2, count);
                    break;
            }

        } while (option != 4);

        System.out.println("Program terminated.");
    }

    public static int addParticipant(int[][] participants, int count, Scanner scanner, int DORSAL, int BEST_MARK) {
        
        
        System.out.print("Enter dorsal number: ");  
        participants [count] [0] = scanner.nextInt();
        System.out.print("Enter best mark: ");
        participants [count] [1] = scanner.nextInt();
       
        return count + 1;
    }

    public static void sortBydorsal(int[][] participants, int count, int field, int[][] auxiliar1) {
        int comodin =0;
        auxiliar1 [0][0] = participants[0][0];
        for (int i = 1; i < participants.length; i++) {
           auxiliar1 [0][0] = participants[0][0];
            if (auxiliar1 [i][0] > auxiliar1 [i-1][0]){
                     
           }
            else if(auxiliar1 [i][0] < auxiliar1 [i-1][0]){
            for(int y = i; y>= 0; y--){
            comodin = auxiliar1 [y][0];
            if(auxiliar1 [y][0] > auxiliar1 [y-1][0]){
            auxiliar1 [y][0] = auxiliar1 [y-1][0];
            auxiliar1 [y-1][0]= comodin;
            }
            else{
            break;
            }
            }
            
            }
            
            
               
        
           
        }
    }
    public static void sortBymarca(int[][] participants, int count, int field, int[][] auxiliar2) {
              int comodin =0;
        auxiliar2 [0][1] = participants[0][1];
        for (int i = 1; i < participants.length; i++) {
           auxiliar2 [i][1] = participants[i][1];
            if (auxiliar2 [i][1] > auxiliar2 [i-1][1]){
                     
           }
            else if(auxiliar2 [i][1] < auxiliar2 [i-1][1]){
            for(int y = i; y>= 0; y--){
            comodin = auxiliar2 [y][1];
            if(auxiliar2 [y][1] < auxiliar2 [y-1][1]){
            auxiliar2 [y][1] = auxiliar2 [y-1][1];
            auxiliar2 [y-1][1]= comodin;
            }
            else{
            break;
            }
            }
            
            }
            
            
               
        
           
        }  
        
    }
        
    

    public static void printParticipants(int[][] participants, int[][] auxiliar1,int[][] auxiliar2, int count) {
        System.out.println("Dorsal, BestMark");
        for (int i=0; i < count; i++ ){
        System.out.println(auxiliar1[i][0] + " " + auxiliar2[i][1]);    
        }
        
    }
}
