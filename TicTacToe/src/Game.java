import java.util.Deque;
import java.util.LinkedList;
import java.util.Scanner;

public class Game {
   private Deque<Player> players;
   private Board board;
   public Player winner;

   public void initializeGame(){
        players = new LinkedList<>();
        Player P1= new Player("Shruti",PieceType.X);
        Player P2= new Player("Priya", PieceType.O);
        players.offer(P1);
        players.offer(P2);
        this.board= new Board(3);
   }

   public GameStatus playGame(){
       boolean gameEnds= false;
       int countMoves=0;
       while(!gameEnds && countMoves< (board.size*board.size)){
           board.printBoard();
           Player currentPlayer= players.pollFirst();
           System.out.println(currentPlayer.getName() + ", Please enter row and column.");
           Scanner scanner= new Scanner(System.in);
           String input= scanner.nextLine();
           String[] values= input.split(",");
           int row= Integer.parseInt(values[0]);
           int col= Integer.parseInt(values[1]);
           if(!isValidMove(row,col) || board.gameBoard[row][col]!=null) {
              System.out.println("Oops! that's an invalid move, please try again.");
               players.addFirst(currentPlayer);
              continue;
           }
           else{
               board.addPiece(row,col,currentPlayer.getPieceType());
               countMoves++;
           }
           if(checkForWinner(row,col,currentPlayer.getPieceType())) {
               winner = currentPlayer;
               gameEnds = true;
               return GameStatus.WIN;
           }
           players.addLast(currentPlayer);
       }
       return GameStatus.DRAW;
   }
   public boolean isValidMove(int row,int col){
      if(row>=0 && row< board.size && col>=0 && col<board.size) return true;
      else return false;
   }
   public boolean checkForWinner (int row, int col, PieceType PieceType){
       for (int i=0;i<board.size;i++){
                if (board.gameBoard[row][i]!=PieceType || board.gameBoard[row][i]==null) break;
                if(i==board.size-1) return true;

       }
       for (int i=0;i<board.size;i++){
           if (board.gameBoard[i][col]!=PieceType || board.gameBoard[i][col]==null) break;
           if(i==board.size-1) return true;

       }
       for (int i=0;i<board.size;i++){
           if (board.gameBoard[i][i]!=PieceType || board.gameBoard[i][i]==null) break;
           if(i==board.size-1) return true;

       }
       for (int i=0;i< board.size;i++){
           if (board.gameBoard[board.size-i-1][i]!=PieceType || board.gameBoard[board.size-i-1][i]==null) break;
           if(i==board.size-1) return true;
       }
        return false;
   }


}
