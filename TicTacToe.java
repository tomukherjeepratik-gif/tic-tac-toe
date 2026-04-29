import java.util.Random;
import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {
        // --- Use Case: Toss and Symbol Assignment ---
        System.out.println("Performing coin toss to decide who starts...");
        
        // 1. Random Number Generation
        Random random = new Random();
        int toss = random.nextInt(2); // Generates 0 or 1
        
        // 3. Game State Variables
        int currentPlayer;
        char player1Symbol;
        char player2Symbol;

        // 2. Conditional Logic
        if (toss == 0) {
            currentPlayer = 1;
            player1Symbol = 'X';
            player2Symbol = 'O';
            System.out.println("Player 1 won the toss and will start!");
        } else {
            currentPlayer = 2;
            player1Symbol = 'O';
            player2Symbol = 'X';
            System.out.println("Player 2 won the toss and will start!");
        }
        
        System.out.println("Player 1 Symbol: " + player1Symbol);
        System.out.println("Player 2 Symbol: " + player2Symbol);
        System.out.println();

        // --- Use Case: Board Initialization ---
        System.out.println("Initializing the board...");

        // 1. 2D Array (Board Representation)
        char[][] board = new char[3][3];

        // 2. Initialization Logic & 3. Nested Loops
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }

        printBoard(board);

        // --- Use Case 8: Game Loop (Continue gameplay until win or draw) ---
        boolean gameEnded = false; // Game State Flag
        Scanner scanner = new Scanner(System.in);
        
        while (!gameEnded) { // While Loop
            System.out.println("\n--- Player " + currentPlayer + "'s Turn ---");
            int slot;
            int row, col;
            
            // Loop until a valid move is made
            while (true) {
                if (currentPlayer == 1) { // Assuming Player 1 is Human
                    slot = getPlayerInput(scanner);
                    System.out.println("Player 1 selected slot: " + slot);
                } else { // Assuming Player 2 is Computer
                    System.out.println("Player 2 (Computer) is making a move...");
                    slot = getComputerInput(random, board);
                    System.out.println("Player 2 selected slot: " + slot);
                }
                
                int[] indices = convertSlotToIndices(slot);
                row = indices[0];
                col = indices[1];
                
                if (isValidMove(row, col, board)) {
                    System.out.println("Move accepted.");
                    break;
                } else {
                    System.out.println("Move rejected. Invalid or occupied slot. Try again.");
                }
            }
            
            // --- Use Case 6: Update the board with the given symbol ---
            char currentSymbol = (currentPlayer == 1) ? player1Symbol : player2Symbol;
            placeMove(row, col, currentSymbol, board);
            System.out.println("Board updated!");
            
            printBoard(board);
            
            // Check win/draw
            if (checkWin(board, currentSymbol)) {
                System.out.println("Player " + currentPlayer + " wins!");
                gameEnded = true;
            } else if (checkDraw(board)) {
                System.out.println("It's a draw!");
                gameEnded = true;
            } else {
                // Turn Switching
                currentPlayer = (currentPlayer == 1) ? 2 : 1;
            }
        }

        scanner.close();
    }

    // Method to print the board
    public static void printBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (j == 2) {
                    System.out.print(board[i][j]);
                } else {
                    System.out.print(board[i][j] + " ");
                }
            }
            System.out.println();
        }
    }

    // Method to handle user input for slot selection
    public static int getPlayerInput(Scanner scanner) {
        System.out.print("Enter a slot number (1-9): ");
        return scanner.nextInt();
    }

    // Method to convert slot number to row and column indices
    public static int[] convertSlotToIndices(int slot) {
        int zeroBasedIndex = slot - 1; // Zero-based Indexing
        int row = zeroBasedIndex / 3;  // Division for row
        int col = zeroBasedIndex % 3;  // Modulo for column
        return new int[]{row, col};
    }

    // Method to validate if the move is within bounds and the cell is empty
    public static boolean isValidMove(int row, int col, char[][] board) {
        // Boundary Checking
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }
        // Check if cell is empty
        if (board[row][col] != '-') {
            return false;
        }
        return true;
    }

    // Method to place the symbol on the board
    public static void placeMove(int row, int col, char symbol, char[][] board) {
        board[row][col] = symbol; // State Update using Array Indexing
    }

    // --- Use Case 7: Computer Move ---
    // Method to handle computer input for slot selection
    public static int getComputerInput(Random random, char[][] board) {
        int slot;
        while (true) {
            slot = random.nextInt(9) + 1; // Generate random slot 1-9
            int[] indices = convertSlotToIndices(slot); // Convert to indices
            if (isValidMove(indices[0], indices[1], board)) { // Validate move
                break; // Valid move found, exit loop
            }
        }
        return slot;
    }

    // --- Use Case 9: Detect Win ---
    // Method to check if a player has won the game
    public static boolean checkWin(char[][] board, char symbol) {
        // Loop-Based Checks for Rows and Columns
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) ||
                (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol)) {
                return true;
            }
        }
        // Pattern Matching and Logical Conditions for Diagonals
        if ((board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) ||
            (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol)) {
            return true;
        }
        return false;
    }

    // Method to check for a draw
    public static boolean checkDraw(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == '-') {
                    return false;
                }
            }
        }
        return true;
    }
}
