package TicTacToe.Model;

import lombok.Getter;

@Getter
public class PlayerPiece {
    public PieceType pieceType;
    public PlayerPiece(PieceType pieceType){
        this.pieceType=pieceType;
    }
}
