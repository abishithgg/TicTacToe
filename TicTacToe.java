<<<<<<< HEAD
public class TicTacToe {
    public static void main(String[] args) {
        // 1. Create a 3x3 2D array
        char[][] board = new char[3][3];

        // 2. Initialization Logic: Fill with '-'
        for (int i = 0; i < 3; i++) {       // Outer loop (rows)
            for (int j = 0; j < 3; j++) {   // Inner loop (columns)
=======
import java.util.Random;

public class TicTacToe {
    public static void main(String[] args) {

        // UC1: Board
        char[][] board = new char[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
>>>>>>> UC2
                board[i][j] = '-';
            }
        }

<<<<<<< HEAD
        // 3. Print the Board
        System.out.println("Current Game Board:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " "); // Print cell + space
            }
            System.out.println(); // Move to the next line after each row
=======
        // UC2: Toss
        Random rand = new Random();
        int toss = rand.nextInt(2); // 0 or 1

        char player1Symbol, player2Symbol, currentPlayer;

        if (toss == 0) {
            player1Symbol = 'X';
            player2Symbol = 'O';
            currentPlayer = player1Symbol;
            System.out.println("Player 1 starts with X");
        } else {
            player1Symbol = 'O';
            player2Symbol = 'X';
            currentPlayer = player2Symbol;
            System.out.println("Player 2 starts with X");
        }

        // Display board
        System.out.println("\nCurrent Game Board:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
>>>>>>> UC2
        }
    }
}