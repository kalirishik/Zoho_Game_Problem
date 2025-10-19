import java.util.Scanner;

public class BrickBreaker_Game {
    static final int SIZE = 7;
    static final char WALL = 'w';
    static final char EMPTY = ' ';

    static final char GROUND = 'g';
    static final char BALL = 'o';

    static char[][] grid = new char[SIZE][SIZE];
    static int[][] bricks = new int[SIZE][SIZE];

    // Ball start position (row, col) - 0-based
    static int startRow = SIZE - 1;
    static int startCol = 3;
    static int ballRow = startRow;
    static int ballCol = startCol;
    static int ballCount = 5;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        initGrid();

        // Example input prompt
        System.out.print("Enter number of bricks: ");
        int n = readIntSafe(sc);

        System.out.println("Enter bricks as: row col [strength]");
        System.out.println("Rows and cols are 0-based (0..6). Typical brick area is rows 1..5 and cols 1..5.");
        for (int i = 0; i < n; i++) {
            System.out.print("Brick " + (i + 1) + ": ");
            String line = sc.nextLine().trim();
            if (line.isEmpty()) { i--; continue; }
            String[] parts = line.split("\\s+");
            if (parts.length < 2) {
                System.out.println("Need at least row and col. Try again.");
                i--;
                continue;
            }
            try {
                int r = Integer.parseInt(parts[0]);
                int c = Integer.parseInt(parts[1]);
                int s = 1;
                if (parts.length >= 3) s = Math.max(1, Integer.parseInt(parts[2]));
                if (!isInsidePlayable(r, c)) {
                    System.out.println("Invalid brick position (must be inside walls). Try again.");
                    i--;
                    continue;
                }
                bricks[r][c] = s;
                grid[r][c] = (char) ('0' + Math.min(9, s)); // show digit (1..9)
            } catch (NumberFormatException ex) {
                System.out.println("Invalid numbers. Try again.");
                i--;
            }
        }

        // Game loop
        while (true) {
            displayGrid();
            System.out.println("Ball count: " + ballCount);
            if (ballCount <= 0) {
                System.out.println("No lives left. Game Over.");
                break;
            }
            System.out.print("Enter command (St / Lt / Rt) or 'exit': ");
            String cmd = sc.nextLine().trim().toLowerCase();
            if (cmd.equals("exit")) break;
            if (cmd.equals("st") || cmd.equals("st.")) {
                moveStraight();
            } else if (cmd.equals("lt")) {
                moveDiagonal(-1); // left
            } else if (cmd.equals("rt")) {
                moveDiagonal(+1); // right
            } else {
                System.out.println("Invalid command. Use St, Lt or Rt.");
            }

            // small win condition: no bricks left
            if (noBricksLeft()) {
                displayGrid();
                System.out.println("All bricks cleared — You win!");
                break;
            }
            System.out.println("------------------------------------------------");
        }

        sc.close();
    }

    // Initialize grid with walls and ground and place ball
    static void initGrid() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (r == 0 || r == SIZE - 1 || c == 0 || c == SIZE - 1) {
                    grid[r][c] = WALL;
                } else {
                    grid[r][c] = EMPTY;
                }
            }
        }
        // set ground row inside walls (row = SIZE-1 is wall, so use SIZE-1?
        // According to sample, bottom row shows "w g g o g g w" — we will draw ground at row SIZE-1 (inside walls)
        // but because our walls occupy borders, we place 'g' at bottom inner row (row = SIZE-1).
        // To match their example: bottom border is 'w' and the cells before it are 'g' and 'o'.
        // We already set grid[SIZE-1][*] = WALL above, so set row SIZE-1 cells between walls to GROUND:
        for (int c = 1; c < SIZE - 1; c++) grid[SIZE - 1][c] = GROUND;

        // place ball
        ballRow = startRow;
        ballCol = startCol;
        grid[ballRow][ballCol] = BALL;
    }

    static boolean isInsidePlayable(int r, int c) {
        return r > 0 && r < SIZE - 1 && c > 0 && c < SIZE - 1;
    }

    static void displayGrid() {
        System.out.println();
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                System.out.print(grid[r][c]);
                if (c < SIZE - 1) System.out.print(" ");
            }
            System.out.println();
        }
        System.out.println();
    }

    // Move straight up
    static void moveStraight() {
        // clear ball from current position in grid for simulation (we will restore or move)
        grid[ballRow][ballCol] = (ballRow == SIZE - 1) ? GROUND : EMPTY;

        int r = ballRow - 1;
        boolean hit = false;
        while (r >= 0) {
            if (grid[r][ballCol] == WALL) { // hit top wall
                break;
            }
            if (bricks[r][ballCol] > 0) {
                // hit brick
                handleBrickHit(r, ballCol);
                hit = true;
                break;
            }
            r--;
        }

        if (!hit) {
            // missed and hit wall / went to top: reduce life
            ballCount--;
            // ball returns to start
            ballRow = startRow;
            ballCol = startCol;
            grid[ballRow][ballCol] = BALL;
        }
    }

    // Move diagonal with reflection: dir = -1 (left) or +1 (right)
    static void moveDiagonal(int dir) {
        // remove ball from current cell for simulation
        grid[ballRow][ballCol] = (ballRow == SIZE - 1) ? GROUND : EMPTY;

        int r = ballRow;
        int c = ballCol;
        boolean hitBrick = false;
        while (true) {
            int nextR = r - 1;
            int nextC = c + dir;

            // if next cell is outside grid bounds treat it as wall
            if (nextR < 0) {
                // reached top beyond playable area -> miss
                break;
            }

            // If next cell is a wall (top or side)
            if (grid[nextR][nextC] == WALL) {
                // If hitting side wall (nextC==0 or nextC==SIZE-1) reflect horizontally and attempt the same row step
                if (nextC == 0 || nextC == SIZE - 1) {
                    dir = -dir; // reflect horizontally
                    nextC = c + dir; // recompute candidate
                    // if new candidate is still wall (e.g., corner), then it's an actual wall hit -> miss
                    if (grid[nextR][nextC] == WALL) {
                        break; // miss
                    } else {
                        // accept new nextC and continue falling into it
                    }
                } else {
                    // top wall or other wall -> miss
                    break;
                }
            }

            // If brick present
            if (bricks[nextR][nextC] > 0) {
                handleBrickHit(nextR, nextC);
                hitBrick = true;
                break;
            }

            // otherwise empty -> move further diagonally
            r = nextR;
            c = nextC;
            // continue loop
        }

        if (!hitBrick) {
            // missed and hit wall -> decrease life and return ball to start
            ballCount--;
            ballRow = startRow;
            ballCol = startCol;
            grid[ballRow][ballCol] = BALL;
        }
    }

    // Handle a hit on brick at (r,c)
    static void handleBrickHit(int r, int c) {
        bricks[r][c]--;
        if (bricks[r][c] <= 0) {
            // brick destroyed: move ball into this cell
            grid[r][c] = BALL;
            ballRow = r;
            ballCol = c;
            // clean bricks array
            bricks[r][c] = 0;
        } else {
            // brick still alive: update displayed digit, ball returns to start
            int val = bricks[r][c];
            grid[r][c] = (char) ('0' + Math.min(9, val));
            ballRow = startRow;
            ballCol = startCol;
            grid[ballRow][ballCol] = BALL;
        }
    }

    // utility: safe integer read (consumes line if invalid)
    static int readIntSafe(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException ex) {
                System.out.print("Please enter a valid integer: ");
            }
        }
    }

    static boolean noBricksLeft() {
        for (int r = 0; r < SIZE; r++)
            for (int c = 0; c < SIZE; c++)
                if (bricks[r][c] > 0) return false;
        return true;
    }
}
