package TicTacToe;

public class TicTacToe implements BoardGames{
    private Player playerX;
    private Player playerO;
    private Board board;
    private GameContext currentContext;
    private Player currentPlayer;
    public TicTacToe(Player playerX,Player playerO,int row , int col){
        board = new Board(row,col);
        this.playerX = playerX;
        this.playerO = playerO;
        currentContext = new GameContext();
        currentPlayer = playerX;
    }
    @Override
    public void play() {
        do{
            board.printBoard();
            System.out.println(currentPlayer.symbol + " Your Turn");
            Position pos = currentPlayer.playerStrategy.move(board);
            board.makeMove(pos, currentPlayer , currentContext);
            System.out.println(currentPlayer.symbol + " marked the position " + pos.row + " " + pos.col);
            switchPlayer();
        }while(!currentContext.isGameOver());
        System.out.println(currentPlayer.symbol + " Won the game..");
    }
    private void switchPlayer() {
        currentPlayer = (currentPlayer == playerX) ? playerO : playerX;
    }
}
