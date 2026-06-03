
public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Tic Tac Toe game");
        Game ticTacToeGame = new Game();
        ticTacToeGame.initializeGame();
        GameStatus result = ticTacToeGame.playGame();
        System.out.println("Game ends!");
        switch (result) {
            case WIN:
                System.out.print(ticTacToeGame.winner.getName() + " 1,1wins the game");
                break;
            case DRAW:
                System.out.print("It's a DRAW");
                break;
            default:
                System.out.print("Noone wins");
        }
    }
}
