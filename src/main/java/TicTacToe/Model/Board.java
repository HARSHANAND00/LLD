package TicTacToe.Model;

import java.util.ArrayList;

public class Board {
    public int size;
    public PlayerPiece[][] board;

    public Board(int size){
        this.size=size;
        board= new PlayerPiece[size][size];
    }
    public boolean addValue(int r, int c,PlayerPiece playerPiece){
        if(this.board[r][c]!=null)
            return false;
        board[r][c]=playerPiece;
        return true;
    }
    public ArrayList<int[]> findEmptyCell(){
        ArrayList<int[]> emptyCells = new ArrayList<>();
        for(int i=0;i<size;i++){
            for(int j =0;j<size;j++){
                if(board[i][j]==null){
                    emptyCells.add(new int[]{i,j});
                }
            }
        }
        return emptyCells;
    }
    public void printBoard(){
        for(int i=0;i<size;i++){
            for(int j =0;j<size;j++){
                if(board[i][j]!=null)
                    System.out.print(board[i][j].getPieceType()+" ");
                else{
                    System.out.print(null+" ");
                }
            }
            System.out.println();
        }
    }
    public ArrayList<int[]> clearBoard(){
        ArrayList<int[]> emptyCells = new ArrayList<>();
        for(int i=0;i<size;i++){
            for(int j =0;j<size;j++){
                board[i][j]=null;
            }
        }
        return emptyCells;
    }
}
