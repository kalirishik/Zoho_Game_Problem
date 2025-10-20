import java.util.*;
public class TicTacToe_Game {
    static int n;
    static char[][] board;
    static char currentPlayer;
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of the Board (nxn):");
        n=sc.nextInt();
        board=new char[n][n];
        initializeBoard();
        currentPlayer='X';
        int moves=0;
        boolean gameWon=false;
        while(moves< n*n && !gameWon){
            printBoard();
            System.out.printf("Player %c, Enter your Move (Row & Column): ",currentPlayer);
            int row=sc.nextInt();
            int col=sc.nextInt();

            if(isValidMove(row,col)){
                board[row][col]=currentPlayer;
                moves++;
                if(checkWin(row,col)){
                    gameWon=true;
                    printBoard();
                    System.out.printf("Player %c Wins!",currentPlayer);
                }
                else
                    currentPlayer = currentPlayer=='X'?'O':'X';
            }
            else
                System.out.println("Invalid Move. Try Again");
        }

        if(!gameWon){
            printBoard();
            System.out.println("The Game is Drawn");
        }

        sc.close();
    }
    public static void initializeBoard(){
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j]='-';
            }
        }
    }
    public static void printBoard(){
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static boolean isValidMove(int row,int col){
        return row>=0 && row<n && col>=0 && col<n && board[row][col]=='-';
    }

    public static boolean checkWin(int row, int col){
        return checkRow(row) || checkCol(col) || checkDiagonals();
    }

    public static boolean checkRow(int row){
        for(int col=0;col<n;col++){
            if(board[row][col]!=currentPlayer)
                return false;
        }
        return true;
    }
    public static boolean checkCol(int col){
        for(int row=0;row<n;row++){
            if(board[row][col]!=currentPlayer)
                return false;
        }
        return true;
    }
    public static boolean checkDiagonals(){
        boolean diag1=true, diag2=true;
        for(int i=0;i<n;i++){
            if(board[i][i]!=currentPlayer)
                diag1=false;
            if(board[i][n-i-1]!=currentPlayer)
                diag2=false;
        }
        return diag1 || diag2;
    }
}

//Output:
//
//Enter the size of the Board (nxn):3
//        - - -
//        - - -
//        - - -
//        Player X, Enter your Move (Row & Column): 0 0
//        X - -
//        - - -
//        - - -
//        Player O, Enter your Move (Row & Column): 0 1
//        X O -
//        - - -
//        - - -
//        Player X, Enter your Move (Row & Column): 1 1
//        X O -
//        - X -
//        - - -
//        Player O, Enter your Move (Row & Column): 0 2
//        X O O
//        - X -
//        - - -
//        Player X, Enter your Move (Row & Column): 2 2
//        X O O
//        - X -
//        - - X
//Player X Wins!
