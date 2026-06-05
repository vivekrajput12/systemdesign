package TicTacToe;

public class XturnState implements GameState{

    @Override
    public void next(GameContext context , Player player , boolean isGameOver) {
        if(isGameOver){
            context.setCurrentState(player.symbol == Symbol.X ? new XwonState() : new OwonState());
        }
        context.setCurrentState(new OturnState());
    }

    @Override
    public boolean isGameOver() {
        return false;
    }
}
