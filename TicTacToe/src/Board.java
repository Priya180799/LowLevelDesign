public class Board {
    public int size;
    public PieceType[][] gameBoard;

    public Board(int size){
        this.size=size;
        this.gameBoard= new PieceType[size][size];
    }
    public void addPiece(int row, int col,PieceType pieceType){
        gameBoard[row][col]=pieceType;
    }
    public void printBoard(){
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if(gameBoard[i][j]!=null) System.out.print(gameBoard[i][j].getPieceType()+" | ");
                else System.out.print(" |  ");
            }
            System.out.println();
        }
    }

}
