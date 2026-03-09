package TicTacToe;

import ParkingLot.model.Ticket;
import TicTacToe.Model.*;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class TicTacToe {
    Deque<Player> q=new ArrayDeque<>();
    Board board;
    boolean noWinner=true;
    TicTacToe(int n){
        this.board= new Board(n);
    }
    public void intializeGame(){
        PlayerPiece playerPieceX = new PlayerPieceX();
        PlayerPiece playerPieceO = new PlayerPieceO();
        Player player1 = new Player("Player 1",new PlayerPieceX());
        Player player2 = new Player("Player 2", new PlayerPieceO());
        q.offer(player1);
        q.offer(player2);
        System.out.println("Game Started");
    }
    public String StartGame(){
        while(noWinner) {
            Player current = q.pollFirst();
            board.printBoard();
            System.out.print("Player:" + current.getName() + " Enter row,column: ");
            Scanner inputScanner = new Scanner(System.in);
            String s = inputScanner.nextLine();
            String[] values = s.split(",");
            int inputRow = Integer.valueOf(values[0]);
            int inputColumn = Integer.valueOf(values[1]);
            boolean success = board.addValue(inputRow,inputColumn,current.getPlayerPiece());
            if(!success){
                System.out.println("Incorredt possition chosen, try again");
                q.addFirst(current);
                continue;
            }
            q.addLast(current);

            boolean winner = isThereWinner(inputRow, inputColumn, current.getPlayerPiece().getPieceType());
            if(winner) {
                return current.Name;
            }

        }
        return "Draw";
    }
    public boolean isThereWinner(int row, int column, PieceType pieceType) {

        boolean rowMatch = true;
        boolean columnMatch = true;
        boolean diagonalMatch = true;
        boolean antiDiagonalMatch = true;

        //need to check in row
        for(int i=0;i<board.size;i++) {

            if(board.board[row][i] == null || board.board[row][i].pieceType != pieceType) {
                rowMatch = false;
            }
        }

        //need to check in column
        for(int i=0;i<board.size;i++) {

            if(board.board[i][column] == null || board.board[i][column].pieceType != pieceType) {
                columnMatch = false;
            }
        }

        //need to check diagonals
        for(int i=0, j=0; i<board.size;i++,j++) {
            if (board.board[i][j] == null || board.board[i][j].pieceType != pieceType) {
                diagonalMatch = false;
            }
        }

        //need to check anti-diagonals
        for(int i=0, j=board.size-1; i<board.size;i++,j--) {
            if (board.board[i][j] == null || board.board[i][j].pieceType != pieceType) {
                antiDiagonalMatch = false;
            }
        }

        return rowMatch || columnMatch || diagonalMatch || antiDiagonalMatch;
    }

}
