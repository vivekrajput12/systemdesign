package TicTacToe;

public class XwonState implements GameState{
    @Override
    public void next(GameContext context , Player player , boolean isGameOver) {

    }

    @Override
    public boolean isGameOver() {
        return true;
    }
}
