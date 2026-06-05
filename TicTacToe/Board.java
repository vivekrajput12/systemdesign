package TicTacToe;

public class Board {
    private int rows;
    private int cols;
    public Symbol[][] board;
    public Board(int rows ,int cols){
        this.cols = cols;
        this.rows = rows;
        board = new Symbol[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                board[i][j] = Symbol.EMPTY;
            }
        }
    }
    public void printBoard() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (j != 0) System.out.print("|");
                System.out.print(board[i][j]);
            }
            System.out.println();
        }
    }
    public void makeMove(Position pos, Player currentPlayer , GameContext context) {
        board[pos.row][pos.col] = currentPlayer.symbol;
        if(isWinningMove(pos.row,pos.col, currentPlayer.symbol)){
            context.currentState.next(context ,currentPlayer , true);
        }
        context.currentState.next(context ,currentPlayer , false);
    }
    public boolean isWinningMove(int r, int c, Symbol symbol) {

        int size = rows;

        // row
        for (int j = 0; j < size; j++)
            if (board[r][j] != symbol) return false;

        // column
        for (int i = 0; i < size; i++)
            if (board[i][c] != symbol) return false;

        // main diagonal
        if (r == c) {
            for (int i = 0; i < size; i++)
                if (board[i][i] != symbol) return false;
        }

        // anti-diagonal
        if (r + c == size - 1) {
            for (int i = 0; i < size; i++)
                if (board[i][size - 1 - i] != symbol) return false;
        }

        return true;
    }

    boolean isValidMove(Position p){
        if(p.row < rows && p.col< cols &&  board[p.row][p.col] == Symbol.EMPTY){
            return true;
        }
        return false;
    }

}
