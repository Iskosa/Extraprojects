package extraPoints;

import java.util.Scanner;

public class MazeExplorer {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int[][] maze= {
                {1,1,1,1,1},
                {1,0,0,0,1},
                {1,1,1,0,1},
                {1,2,0,0,1},
                {1,1,1,1,1}
        };
        int playerRow =1;
        int playerColumn = 1;
        int moves = 0;
        System.out.println("Legend: # Wall, . path, E exit, P player");
        while(true){
            showMaze(maze,playerRow,playerColumn);
            System.out.println();

            System.out.print("Move: ");
            String option = scanner.nextLine();

            if(option.equals("Exit")){
                System.out.println(moves);
                break;
            }

            if (option.equals("right")){
                if(maze[playerRow][playerColumn+1]==0){
                    playerColumn++;
                    moves++;
                }
                else if(maze[playerRow][playerColumn+1]==2){
                    playerColumn++;
                    moves++;
                    System.out.println("Win");
                    System.out.println(moves);
                    break;
                }
            }
            else if(option.equals("left")) {
             if (maze[playerRow][playerColumn-1] == 0) {
                    playerColumn--;
                    moves++;
                }
             else if (maze[playerRow][playerColumn-1] == 2) {
                 playerColumn--;
                 moves++;
                 System.out.println("Win");
                 System.out.println(moves);
                 break;

             }
            }
            else if(option.equals("up")) {
                if (maze[playerRow-1][playerColumn] == 0) {
                    playerRow--;
                    moves++;
                }
                else if (maze[playerRow-1][playerColumn] == 2) {
                    playerRow--;
                    moves++;
                    System.out.println("Win");
                    System.out.println(moves);
                    break;
                }
            }
            else if(option.equals("down")) {
                if (maze[playerRow+1][playerColumn] == 0) {
                    playerRow++;
                    moves++;
                }
                else if (maze[playerRow+1][playerColumn] == 2) {
                    playerRow++;
                    moves++;
                    System.out.println("Win");
                    System.out.println(moves);
                    break;

                }

            }
            else {
                System.out.println("Invalid move");
            }

        }

    }
    public static void showMaze(int[][] maze,int playerRow, int playerColumn){
        for (int i = 0;i<maze.length;i++){
            System.out.println();
            for(int j = 0;j<maze[i].length;j++){
                if (i==playerRow && j==playerColumn){
                    System.out.print("P" + " ");
                }
                else if(maze[i][j]==1){
                    System.out.print("#"+ " ");
                }
                else if(maze[i][j]==0){
                    System.out.print("."+ " ");
                }
                else if (maze[i][j]==2){
                    System.out.print("E"+ " ");
                }
            }
        }
    }
}
