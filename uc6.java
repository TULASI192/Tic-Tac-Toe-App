public class uc6 {

    static char[][] board = new char[3][3];

    public static void main(String[] args) {

        // Initialize board with empty spaces
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }

        // Sample move
        placeMove(0, 0, 'X');

        // Print updated board
        printBoard();
    }

    // Method to place move on board
    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // Method to print board
    static void printBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
} 