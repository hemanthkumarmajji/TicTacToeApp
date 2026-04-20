import java.util.Random;
import java.util.Scanner;

/**
 * TicTacToe
 * UC5 validates whether a move is inside the board boundaries
 * and whether the selected cell is empty.
 */
public class TicTacToe {

    static boolean isHumanTurn;
    static char humanSymbol;
    static char computerSymbol;
    static char[][] board = new char[3][3];

    /**
     * Entry point of the program. Tests the validation logic
     * using the row and column values converted from the user's slot.
     */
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
        
        // --- UC5: Test if the move is valid ---
        System.out.println("Is move valid? " + isValidMove(row, col));
    }

    // --- UC5 Method Below ---
    /**
     * Checks if the given row and column are within bounds
     * and if the target cell is empty.
     * Input: Row, Column
     * Output: true if valid, false otherwise.
     */
    static boolean isValidMove(int row, int col) {
        // 1. Check boundaries (0 to 2)
        if (row >= 0 && row <= 2 && col >= 0 && col <= 2) {
            // 2. Check if the cell is empty
            if (board[row][col] == '-') {
                return true;
            }
        }
        return false; // If either condition fails, the move is invalid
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