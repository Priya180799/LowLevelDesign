public class Player {
    private final String name;
    public final PieceType PieceType;

    public Player(String name, PieceType PieceType){
        this.name= name;
        this.PieceType=PieceType;
    }
    public String getName(){
        return name;
    }
    public PieceType getPieceType(){
        return PieceType;
    }

}
