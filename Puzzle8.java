//Maria Antoniadou AM: 5177
//Eleni Papazoglou AM: 5323

import java.util.Scanner;
 
public class Puzzle8{

  public static void main(String[] args){

     int[][] initialMatrix = new int[3][3];

     Scanner scanner = new Scanner(System.in); 

    int method; //metavlhth gia thn apothikeysh ths epiloghs methodoy toy xrhsth apo to input

     do{
        System.out.println("Text number '1' for Ucs method or '2' for Astar method to solve the 8-puzzle :");
        method = scanner.nextInt(); //pairnei to input
        if(method != 1 && method != 2){
           System.out.println("Wrong number. Choose between 1 or 2 ");
        }
     
     }while(method != 1 && method!=2); //xana rwtaei gia oso toy dinw lathos arithmo

     System.out.println("Please enter 9 different number between 0 to 9: ");
     for(int i=0; i<3 ; i++){
        for(int j=0; j<3; j++){
           int input = scanner.nextInt();
            initialMatrix[i][j]=input;
        }
     }

     //typvnv thn arxikh katastash
     System.out.println("INITIAL STATE: ");
     for(int i=0; i<3 ; i++){
        for(int j=0; j<3; j++){
            System.out.print(initialMatrix[i][j] + " ");
        }
        System.out.println();
     }

     scanner.close();

     if(method == 1){
        Ucs s = new Ucs(initialMatrix);
        s.Ucs_Solution(); //kalei thn methodo Ucs
     }else if(method == 2){
        Astar a = new Astar(initialMatrix);
        a.Astar_Solution(); //kalei thn methodo Astar
     }

  }
   
}
