package TicTacToe.Model;

import lombok.Getter;

@Getter
public class Player {
    public String Name;
    public PlayerPiece playerPiece;
    public Player(String Name, PlayerPiece playerPiece){
        this.Name=Name;
        this.playerPiece=playerPiece;
    }
}
