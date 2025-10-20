import java.util.*;

public class Snake_Game {
    public static void main(String[] args) {
        SnakeGame snakeGame=new SnakeGame(6,6);
        snakeGame.start();

    }
}
class Node{
    int row,col;
    Node(int row, int col){
        this.row=row;
        this.col=col;
    }
}
class SnakeGame{
    private char[][] board;
    private Queue<Node> snakeBody;
    private Queue<Node> foodQueue;
    private Random random;
    private int currentRow=0;
    private int currentCol=0;
    private char currentHead='▶';
    public SnakeGame(int row,int col){
        board=new char[row][col];
        snakeBody=new LinkedList<>();
        foodQueue=new LinkedList<>();
        random=new Random();

        snakeBody.add(new Node(0,0));
        board[0][0]=currentHead;

        generateFoodPositions();
        placeFood();
    }

    public void start(){
        Scanner scanner=new Scanner(System.in);
        printBoard();

        while(true){
            System.out.print("Enter the Move (U,D,L,R): ");
            char move=scanner.next().toUpperCase().charAt(0);
            if(makeMove(move))
                printBoard();
            else{
                System.out.println("Game Over!");
                break;
            }
        }
        scanner.close();
    }

    public boolean makeMove(char direction){
        int newRow=currentRow,newCol=currentCol;
        char newHead='\0';
        switch(direction){
            case 'U':
                newRow--;
                newHead='▲';
                break;
            case 'D':
                newRow++;
                newHead='▼';
                break;
            case 'L':
                newCol--;
                newHead='◀';
                break;
            case 'R':
                newCol++;
                newHead='▶';
                break;
            default:
                System.out.println("Invalid Move, Use UP-U, DOWN-D, RIGHT-R, LEFT-L");
                return true;
        }
        if(!isValidMove(newRow,newCol))
            return false;

        board[currentRow][currentCol]='•';

        if(board[newRow][newCol]=='◉')
            placeFood();
        else{
            Node tail=snakeBody.poll();
            board[tail.row][tail.col]='\0';
        }

        snakeBody.add(new Node(newRow,newCol));
        currentRow=newRow;
        currentCol=newCol;
        currentHead=newHead;
        board[newRow][newCol]=currentHead;
        return true;

    }

    public boolean isValidMove(int row, int col){
        return row>=0 && row<board.length && col>=0 && col<board[0].length && board[row][col]!='•';
    }

    public void generateFoodPositions(){
        foodQueue.add(new Node(0,3)); // manual food queue
        foodQueue.add(new Node(1,3));
        foodQueue.add(new Node(2,3));
        foodQueue.add(new Node(3,3));
    }

    public void placeFood(){
        Node food;
        if(!foodQueue.isEmpty())
            food=foodQueue.poll();
        else{
            do{
                food=new Node(random.nextInt(board.length), random.nextInt(board[0].length)); // Automatic Place Food via Random Class
            }while(board[food.row][food.col]!='\0');
        }
        board[food.row][food.col]='◉';

    }

    public void printBoard(){
        for(char[] row:board){
            for(char cell:row){
                System.out.print((cell=='\0'?'■':cell)+" ");
            }
            System.out.println();
        }
        System.out.println();
    }

}

//Output:

//        ▶ ■ ■ ◉ ■ ■
//        ■ ■ ■ ■ ■ ■
//        ■ ■ ■ ■ ■ ■
//        ■ ■ ■ ■ ■ ■
//        ■ ■ ■ ■ ■ ■
//        ■ ■ ■ ■ ■ ■
//
//Enter the Move (U,D,L,R): r
//        ■ ▶ ■ ◉ ■ ■
//        ■ ■ ■ ■ ■ ■
//        ■ ■ ■ ■ ■ ■
//        ■ ■ ■ ■ ■ ■
//        ■ ■ ■ ■ ■ ■
//        ■ ■ ■ ■ ■ ■
//
//Enter the Move (U,D,L,R): r
//        ■ ■ ▶ ◉ ■ ■
//        ■ ■ ■ ■ ■ ■
//        ■ ■ ■ ■ ■ ■
//        ■ ■ ■ ■ ■ ■
//        ■ ■ ■ ■ ■ ■
//        ■ ■ ■ ■ ■ ■
//
//Enter the Move (U,D,L,R): r
//        ■ ■ • ▶ ■ ■
//        ■ ■ ■ ◉ ■ ■
//        ■ ■ ■ ■ ■ ■
//        ■ ■ ■ ■ ■ ■
//        ■ ■ ■ ■ ■ ■
//        ■ ■ ■ ■ ■ ■
//
//Enter the Move (U,D,L,R): d
//        ■ ■ • • ■ ■
//        ■ ■ ■ ▼ ■ ■
//        ■ ■ ■ ◉ ■ ■
//        ■ ■ ■ ■ ■ ■
//        ■ ■ ■ ■ ■ ■
//        ■ ■ ■ ■ ■ ■