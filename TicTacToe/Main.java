package TicTacToe;
/*
board
symbol
player
game state
 */
public class Main {
    public static void main(String []args){
        Player playerX = new Player(Symbol.X , new HumanStrategy());
        Player playerO = new Player(Symbol.O , new HumanStrategy());
        TicTacToe ticTacToe = new TicTacToe(playerX , playerO ,3 , 3);
        ticTacToe.play();
    }
}