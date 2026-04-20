import java.util.Random;
import java.util.Scanner;

/**
 * TicTacToe
 * UC4 converts a user-entered slot number (1-9) into corresponding
 * row and column indices of a 2D array.
 */
public class TicTacToe {

    static boolean isHumanTurn;
    static char humanSymbol;
    static char computerSymbol;
    static char[][] board = new char[3][3];

    /**
     * Entry point of the program. Demonstrates slot-to-index conversion
     * using a sample slot value from the user.
     */
    public static void main(String[] args) {
        initializeBoard();
        printBoard();
        
        tossAndAssignSymbols();
        displayTossResult();

        int slot = getUserSlot();
        System.out.println("Slot entered: " + slot);
        
        // --- UC4: Test the math conversion ---
        System.out.println("Row: " + getRowFromSlot(slot));
        System.out.println("Column: " + getColFromSlot(slot));
    }

    // --- UC4 Methods Below ---
    /**
     * Converts slot number into row index using zero-based indexing.
     * Input: Slot number (1-9)
     * Output: Row index (0-2)
     */
    static int getRowFromSlot(int slot) {
        // Subtract 1 to make it 0-based, then divide by 3
        return (slot - 1) / 3;
    }

    /**
     * Converts slot number into column index using modulo operation.
     * Input: Slot number (1-9)
     * Output: Column index (0-2)
     */
    static int getColFromSlot(int slot) {
        // Subtract 1 to make it 0-based, then find the remainder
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