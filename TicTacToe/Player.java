package TicTacToe;

public class Player {
    public Symbol symbol;
    public PlayerStrategy playerStrategy;
    public Player(Symbol symbol , PlayerStrategy playerStrategy){
        this.symbol = symbol;
        this.playerStrategy = playerStrategy;
    }
}
