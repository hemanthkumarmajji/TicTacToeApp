import java.util.Random;
import java.util.Scanner; // <-- We added Scanner here!

/**
 * TicTacToe
 * UC3 reads a slot number (1-9) entered by the user. This use case
 * focuses only on input handling without validation.
 */
public class TicTacToe {

    // --- UC2 Variables ---
    static boolean isHumanTurn;
    static char humanSymbol;
    static char computerSymbol;

    // --- UC1 Variables ---
    static char[][] board = new char[3][3];

    /**
     * Entry point of the program.
     */
    public static void main(String[] args) {
        // --- UC1: Show the empty board ---
        initializeBoard();
        printBoard();
        
        // --- UC2: Do the coin toss ---
        tossAndAssignSymbols();
        displayTossResult();

        // --- UC3: Accept User Slot Input ---
        // The program will pause here and wait for you to type a number!
        int slot = getUserSlot();
        System.out.println("Slot entered: " + slot);
    }

    // --- UC3 Method Below ---
    /**
     * Reads an integer slot value from the user.
     * Input: Scanner object
     * Output: Slot number (1-9)
     * Hint: Validation will be added in later use cases.
     */
    static int getUserSlot() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a slot number (1-9): ");
        int slot = scanner.nextInt(); // This grabs the number you type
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