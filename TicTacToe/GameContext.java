package TicTacToe;

public class GameContext {
    public GameState currentState;
    public GameContext(){
        this.currentState = new XturnState();
    }
    public void setCurrentState(GameState currentState){
        this.currentState = currentState;
    }

    public boolean isGameOver(){
        return currentState.isGameOver();
    }
    public GameState getCurrentState(){
        return currentState;
    }
}
