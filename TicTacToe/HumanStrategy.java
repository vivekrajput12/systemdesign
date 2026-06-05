package TicTacToe;

import java.util.Scanner;

public class HumanStrategy implements PlayerStrategy{
//    Board board;
    Scanner scanner;
    public HumanStrategy(){
        scanner = new Scanner(System.in);
    }
    @Override
    public Position move(Board board) {
//        this.board = board;
        while (true) {
            System.out.println("Enter row and column (e.g., 1 2):");
            int row = scanner.nextInt();
            int col = scanner.nextInt();
            Position position = new Position(row , col);
            if (board.isValidMove(position)){
                return position;
            }else{
                System.out.println("Try again and enter a valid input ");
            }
        }
    }
}
