public class TicTacToe {

    public static void main(String[] args) {

        //UC2 IMPLEMENTATION


        import java.util.Random;

        public class TicTacToe {

            public static void main(String[] args) {

                // Step 1: Create Random object
                Random rand = new Random();

                // Step 2: Toss (0 or 1)
                int toss = rand.nextInt(2);

                // Step 3: Game state variables
                char player1Symbol, player2Symbol;
                int currentPlayer;

                // Step 4: Conditional logic based on toss
                if (toss == 0) {
                    currentPlayer = 1;
                    player1Symbol = 'X';
                    player2Symbol = 'O';

                    System.out.println("Player 1 won the toss!");
                } else {
                    currentPlayer = 2;
                    player1Symbol = 'X';
                    player2Symbol = 'O';

                    System.out.println("Player 2 won the toss!");
                }

                // Step 5: Display assigned symbols
                System.out.println("Player 1 Symbol: " + player1Symbol);
                System.out.println("Player 2 Symbol: " + player2Symbol);
                System.out.println("Player " + currentPlayer + " will start the game.");
            }
        }