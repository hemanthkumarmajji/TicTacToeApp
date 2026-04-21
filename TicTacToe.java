import java.util.Random;
import java.util.Scanner;

/**
 * TicTacToe
 * UC6 places a player's symbol on the board at the given position.
 * This use case focuses on updating game state.
 */
public class TicTacToe {

    static boolean isHumanTurn;
    static char humanSymbol;
    static char computerSymbol;
    static char[][] board = new char[3][3];

    public static void main(String[] args) {
        initializeBoard();
        printBoard();
        
        tossAndAssignSymbols();
        displayTossResult();

        int slot = getUserSlot();
        System.out.println("Slot entered: " + slot);
        
        int row = getRowFromSlot(slot);
        int col = getColFromSlot(slot);
        System.out.println("Row: " + row);
        System.out.println("Column: " + col);
        
        boolean valid = isValidMove(row, col);
        System.out.println("Is move valid? " + valid);

        // --- UC6: If the move is valid, place it and print the board again! ---
        if (valid) {
            // Figure out which symbol to place based on who won the toss
            char currentSymbol;
            if (isHumanTurn) {
                currentSymbol = humanSymbol;
            } else {
                currentSymbol = computerSymbol;
            }
            
            placeMove(row, col, currentSymbol);
            System.out.println("Move placed!");
            printBoard(); // Let's see the updated board!
        } else {
            System.out.println("Invalid move, cannot place symbol.");
        }
    }

    // --- UC6 Method Below ---
    /**
     * Updates the board by placing the given symbol at
     * the specified row and column.
     * Input: Row, Column, Symbol
     * Hint: Assume the move is already validated.
     */
    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // --- UC5 Method Below ---
    static boolean isValidMove(int row, int col) {
        if (row >= 0 && row <= 2 && col >= 0 && col <= 2) {
            if (board[row][col] == '-') {
                return true;
            }
        }
        return false;
    }

    // --- UC4 Methods Below ---
    static int getRowFromSlot(int slot) {
        return (slot - 1) / 3;
    }

    static int getColFromSlot(int slot) {
        return (slot - 1) % 3;
    }

    // --- UC3 Method Below ---
    static int getUserSlot() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a slot number (1-9): ");
        int slot = scanner.nextInt();
        return slot;
    }

    // --- UC2 Methods Below ---
    static void tossAndAssignSymbols() {
        Random random = new Random();
        int toss = random.nextInt(2); 

        if (toss == 0) {
            isHumanTurn = true; 
            humanSymbol = 'X';
            computerSymbol = 'O';
        } else {
            isHumanTurn = false; 
            computerSymbol = 'X';
            humanSymbol = 'O';
        }
    }

    static void displayTossResult() {
        if (isHumanTurn) {
            System.out.println("Human won the toss! Human plays first.");
        } else {
            System.out.println("Computer won the toss! Computer plays first.");
        }
        System.out.println("Human Symbol: " + humanSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);
    }

    // --- UC1 Methods Below ---
    static void initializeBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col] = '-';
            }
        }
    }

    static void printBoard() {
        System.out.println("-------------");
        for (int row = 0; row < 3; row++) {
            System.out.print("| ");
            for (int col = 0; col < 3; col++) {
                System.out.print(board[row][col] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }
}