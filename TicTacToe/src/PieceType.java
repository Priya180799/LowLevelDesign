public enum PieceType {
    X('X'),
    O('O');

    private final char PieceType;

    PieceType(char PieceType){
        this.PieceType= PieceType;
    }

    public char getPieceType() {
        return PieceType;
    }
}
