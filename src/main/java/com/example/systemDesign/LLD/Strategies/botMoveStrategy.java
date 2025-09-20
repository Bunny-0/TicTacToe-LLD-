package com.example.systemDesign.LLD.Strategies;

import com.example.systemDesign.LLD.Models.Cell;
import com.example.systemDesign.LLD.Models.Game;
import com.example.systemDesign.LLD.Models.Move;
import com.example.systemDesign.LLD.Models.Player;

public class botMoveStrategy implements MovesStrategies{
    @Override
    public Move makeMove(Game game) {

        Cell c[][]= game.getBoard().getCells();

        for(int i=0;i<c.length;i++){

            for(int j=0;j<c[0].length;i++){

                if(c[i][j].getSymbol()==null){

                    Move move=new Move();
                    move.setCell(c[i][j]);
                    int lastMovedPlayerIndex=(game.getLastMovedPlayerIndex()+1)%game.getPlayers().size();
                    Player p=game.getPlayers().get(lastMovedPlayerIndex);
                    move.setPlayer(p);
                    move.setSymbol(p.getSymbol());
                    return move;
                }
            }
        }
        return  null;

    }
}
