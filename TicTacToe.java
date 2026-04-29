public class TicTacToe {
    public static void main(String[] args) {
        // 1. 2D Array (Board Representation)
        // The program creates and initializes the board.
        char[][] board = new char[3][3];

        // 2. Initialization Logic & 3. Nested Loops
        // Before displaying the board, all positions must be empty.
        // Each cell is initialized with a placeholder symbol like '-'
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }

        // The program prints the board on the console in a readable format.
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                // Add space between columns for readability
                if (j == 2) {
                    System.out.print(board[i][j]);
                } else {
                    System.out.print(board[i][j] + " ");
                }
            }
            System.out.println(); // Move to the next line after each row
        }
    }
}
