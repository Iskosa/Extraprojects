package extraPoints;

import java.util.Random;
import java.util.Scanner;

public class Battleship {
    public static void main(String[] args){
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        char[][] playerBoard = new char[10][10];
        char[][] computerBoard = new char[10][10];
        fillBoard(playerBoard);
        fillBoard(computerBoard);

        int playerShips = 3;
        int computerShips = 3;
        int playerShots = 0;
        int computerShots = 0;

        int placed = 0;
        while(placed<3){
            System.out.println("Place ship " + (placed+1));
            int row = readNumber(scanner,"Row: ");
            int column = readNumber(scanner,"Column: ");
            if(playerBoard[row][column]=='S'){
                System.out.println("Ship is already here");
            }
            else {
                playerBoard[row][column]='S';
                placed++;
            }
        }

        placed = 0;
        while(placed<3){
            int row = random.nextInt(10);
            int column = random.nextInt(10);
            if(computerBoard[row][column]!='S'){
                computerBoard[row][column]='S';
                placed++;
            }
        }

        while(playerShips>0 && computerShips>0){
            showBoards(playerBoard,computerBoard);

            int row = readNumber(scanner,"Your shot row: ");
            int column = readNumber(scanner,"Your shot column: ");

            if(computerBoard[row][column]=='X' || computerBoard[row][column]=='o'){
                System.out.println("You already shot here");
                continue;
            }

            System.out.println("Your shot: row " + row + ", column " + column);
            playerShots++;
            if(computerBoard[row][column]=='S'){
                computerBoard[row][column]='X';
                computerShips--;
                System.out.println("Hit!");
            }
            else {
                computerBoard[row][column]='o';
                System.out.println("Miss.");
            }
            System.out.println("Computer ships left: " + computerShips);

            if(computerShips==0){
                break;
            }

            int compRow = random.nextInt(10);
            int compColumn = random.nextInt(10);
            while(playerBoard[compRow][compColumn]=='X' || playerBoard[compRow][compColumn]=='o'){
                compRow = random.nextInt(10);
                compColumn = random.nextInt(10);
            }

            System.out.println("Computer shot: row " + compRow + ", column " + compColumn);
            computerShots++;
            if(playerBoard[compRow][compColumn]=='S'){
                playerBoard[compRow][compColumn]='X';
                playerShips--;
                System.out.println("Hit!");
            }
            else {
                playerBoard[compRow][compColumn]='o';
                System.out.println("Miss.");
            }
            System.out.println("Your ships left: " + playerShips);
        }

        showBoards(playerBoard,computerBoard);
        showFinal(playerShips,computerShips,playerShots,computerShots);
    }
    public static void fillBoard(char[][] board){
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j]='~';
            }
        }
    }
    public static int readNumber(Scanner scanner,String text){
        while(true){
            System.out.print(text);
            String input = scanner.nextLine();
            if(input.length()==1 && input.charAt(0)>='0' && input.charAt(0)<='9'){
                return input.charAt(0)-'0';
            }
            System.out.println("NEED BE BETWEEN 0 AND 9");
        }
    }
    public static void showBoards(char[][] playerBoard,char[][] computerBoard){
        System.out.println();
        System.out.println("Your board:");
        System.out.println("  0 1 2 3 4 5 6 7 8 9");
        for (int i = 0; i < playerBoard.length; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < playerBoard[i].length; j++) {
                System.out.print(playerBoard[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Computer board:");
        System.out.println("  0 1 2 3 4 5 6 7 8 9");
        for (int i = 0; i < computerBoard.length; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < computerBoard[i].length; j++) {
                if(computerBoard[i][j]=='S'){
                    System.out.print("~ ");
                }
                else {
                    System.out.print(computerBoard[i][j] + " ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void showFinal(int playerShips,int computerShips,int playerShots,int computerShots){
        if(computerShips==0){
            System.out.println("Win");
        }
        else {
            System.out.println("lose");
        }
        System.out.println("Your shots: " + playerShots);
        System.out.println("Computer shots: " + computerShots);
    }
}