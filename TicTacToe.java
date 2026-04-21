import java.util.Random;
import java.util.Scanner;

/**
 * TicTacToe
 * UC7 allows the computer to make a random valid move
 * by reusing slot conversion and validation logic.
 */
public class TicTacToe {

    static boolean isHumanTurn;
    static char humanSymbol;
    static char computerSymbol;
    static char[][] board = new char[3][3];

    public static void main(String[] args) {
        // Setup the board and assign symbols
        initializeBoard();
        tossAndAssignSymbols();
        displayTossResult();
        System.out.println("Initial Board:");
        printBoard();
        
        System.out.println("\n--- Testing UC7: Computer Move ---");
        // Trigger the computer's turn!
        computerMove();
        
        // Print the board to verify the computer placed its symbol
        System.out.println("Board after Computer's turn:");
        printBoard();
    }

    // --- UC7 Method Below ---
    /**
     * Generates random slot values until a valid move is found,
     * then places the computer symbol on the board.
     */
    static void computerMove() {
        Random random = new Random();
        int slot;
        int row;
        int col;
        
        System.out.println("Computer is thinking...");
        
        // Loop continuously until a valid empty slot is found
        while (true) {
            slot = random.nextInt(9) + 1; // Generates a random number from 1 to 9
            row = getRowFromSlot(slot);
            col = getColFromSlot(slot);
            
            // Check if this random slot is empty
            if (isValidMove(row, col)) {
                placeMove(row, col, computerSymbol); // Place the symbol
                System.out.println("Computer chose slot: " + slot);
                break; // We found a valid move, so break out of the loop!
            }
        }
    }

    // --- UC6 Method Below ---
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