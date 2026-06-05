package TicTacToe;

public class OturnState implements GameState{
    @Override
    public void next(GameContext context , Player player , boolean isGameOver) {
        if(isGameOver){
            context.setCurrentState(player.symbol == Symbol.X ? new XwonState() : new OwonState());
        }
        context.setCurrentState(new XturnState());
    }

    @Override
    public boolean isGameOver() {
        return false;
    }
}
