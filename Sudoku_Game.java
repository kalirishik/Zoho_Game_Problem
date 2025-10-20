import java.util.*;
public class Sudoku_Game {
    static int SIZE=9;
    static int EMPTY=0;
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int board[][]=new int[SIZE][SIZE];

        System.out.println("Enter The Sudoku Puzzle (9X9) grid");
        System.out.println("Enter 0 for Empty Cells");
        System.out.println("Enter numbers row by row, separated by spaces");

        for(int i=0;i<SIZE;i++){
            System.out.print("Row "+(i+1)+": ");
            String[] row=sc.nextLine().trim().split(" ");
            for(int j=0;j<SIZE;j++){
                board[i][j]=Integer.parseInt(row[j]);
            }
        }
        System.out.println("\nInput Sudoku:");
        printBoard(board);

        if(solveSudoku(board)){
            System.out.println("\nSolution:");
            printBoard(board);
        }
        else{
            System.out.println("No Solution exists for the input");
        }
        sc.close();
    }
    public static void printBoard(int board[][]){
        for(int i=0;i<SIZE;i++){
            if(i%3==0 && i!=0)
                System.out.println("---------------------");
            for(int j=0;j<SIZE;j++){
                if(j%3==0 && j!=0)
                    System.out.print("| ");

                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static boolean solveSudoku(int board[][]){
        for(int row=0;row<SIZE;row++){
            for(int col=0;col<SIZE;col++){
                if(board[row][col]==EMPTY){
                    for(int num=1;num<=SIZE;num++){
                        if(isValidSudoku(board,row,col,num)){
                            board[row][col]=num;
                            if(solveSudoku(board))
                                return true;
                            else
                                board[row][col]=EMPTY;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
    public static boolean isValidSudoku(int board[][], int row, int col, int num){
        // check row
        for(int i=0;i<SIZE;i++){
            if(board[row][i]==num)
                return false;
        }
        // check column
        for(int j=0;j<SIZE;j++){
            if(board[j][col]==num)
                return false;
        }
        // check 3X3 box
        int boxRow=row-row%3;
        int boxCol=col-col%3;
        for(int i=boxRow;i<boxRow+3;i++){
            for(int j=boxCol;j<boxCol+3;j++){
                if(board[i][j]==num)
                    return false;
            }
        }

        return true;
    }
}

//Output:
//    Enter The Sudoku Puzzle (9X9) grid
//    Enter 0 for Empty Cells
//    Enter numbers row by row, separated by spaces
//    Row 1: 5 3 0 0 7 0 0 0 0
//    Row 2: 6 0 0 1 9 5 0 0 0
//    Row 3: 0 9 8 0 0 0 0 6 0
//    Row 4: 8 0 0 0 6 0 0 0 3
//    Row 5: 4 0 0 8 0 3 0 0 1
//    Row 6: 7 0 0 0 2 0 0 0 6
//    Row 7: 0 6 0 0 0 0 2 8 0
//    Row 8: 0 0 0 4 1 9 0 0 5
//    Row 9: 0 0 0 0 8 0 0 7 9
//    Input Sudoku:
//            5 3 0 | 0 7 0 | 0 0 0
//            6 0 0 | 1 9 5 | 0 0 0
//            0 9 8 | 0 0 0 | 0 6 0
//            ---------------------
//            8 0 0 | 0 6 0 | 0 0 3
//            4 0 0 | 8 0 3 | 0 0 1
//            7 0 0 | 0 2 0 | 0 0 6
//            ---------------------
//            0 6 0 | 0 0 0 | 2 8 0
//            0 0 0 | 4 1 9 | 0 0 5
//            0 0 0 | 0 8 0 | 0 7 9
//    Solution:
//            5 3 4 | 6 7 8 | 9 1 2
//            6 7 2 | 1 9 5 | 3 4 8
//            1 9 8 | 3 4 2 | 5 6 7
//            ---------------------
//            8 5 9 | 7 6 1 | 4 2 3
//            4 2 6 | 8 5 3 | 7 9 1
//            7 1 3 | 9 2 4 | 8 5 6
//            ---------------------
//            9 6 1 | 5 3 7 | 2 8 4
//            2 8 7 | 4 1 9 | 6 3 5
//            3 4 5 | 2 8 6 | 1 7 9


