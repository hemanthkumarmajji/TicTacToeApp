import java.util.Random;

/**
 * TicTacToe
 * UC2 performs a random toss to decide who plays first and assigns
 * symbols (X or O) to the human and computer accordingly.
 */
public class TicTacToe {

    // --- UC2 Variables ---
    static boolean isHumanTurn;
    static char humanSymbol;
    static char computerSymbol;

    // --- UC1 Variables ---
    static char[][] board = new char[3][3];

    /**
     * Entry point of the program. Executes the toss logic and displays
     * the result of turn and symbol assignment.
     */
    public static void main(String[] args) {
        // From UC1: Show the empty board
        initializeBoard();
        printBoard();
        
        // From UC2: Do the coin toss
        tossAndAssignSymbols();
        displayTossResult();
    }

    /**
     * Uses random logic to decide the first player and assigns symbols
     * based on the toss outcome. This method initializes the game state.
     */
    static void tossAndAssignSymbols() {
        Random random = new Random();
        // Generates either a 0 or a 1 (like heads or tails)
        int toss = random.nextInt(2); 

        if (toss == 0) {
            isHumanTurn = true; // Human won the toss
            humanSymbol = 'X';
            computerSymbol = 'O';
        } else {
            isHumanTurn = false; // Computer won the toss
            computerSymbol = 'X';
            humanSymbol = 'O';
        }
    }

    /**
     * Displays the toss result, indicating who plays first and which
     * symbol is assigned to each player.
     */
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