package TicTacToe;

public interface GameState {
    public void next(GameContext context , Player player , boolean isGameOver);
    public boolean isGameOver();
}
