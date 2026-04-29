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

        // Print the board on the console in a readable format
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

        // --- Use Case: User Input Handling & Computer Move ---
        Scanner scanner = new Scanner(System.in);
        int slot;
        
        if (currentPlayer == 1) { // Assuming Player 1 is Human
            slot = getPlayerInput(scanner);
            System.out.println("Player 1 selected slot: " + slot);
        } else { // Assuming Player 2 is Computer
            System.out.println("Player 2 (Computer) is making a move...");
            slot = getComputerInput(random, board);
            System.out.println("Player 2 selected slot: " + slot);
        }
        
        // --- Use Case 4: Convert Slot to Indices ---
        int[] indices = convertSlotToIndices(slot);
        int row = indices[0];
        int col = indices[1];
        System.out.println("Mapped to Row: " + row + ", Column: " + col);

        // --- Use Case 5: Validating the Move ---
        boolean isValid = isValidMove(row, col, board);
        if (isValid) {
            System.out.println("Move accepted.");
            
            // --- Use Case 6: Update the board with the given symbol ---
            char currentSymbol = (currentPlayer == 1) ? player1Symbol : player2Symbol;
            placeMove(row, col, currentSymbol, board);
            System.out.println("Board updated!");
        } else {
            System.out.println("Move rejected. Invalid or occupied slot.");
        }

        scanner.close();
    }

    // Method to handle user input for slot selection
    public static int getPlayerInput(Scanner scanner) {
        System.out.print("Enter a slot number (1-9): ");
        int slot = scanner.nextInt();
        return slot;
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
}
