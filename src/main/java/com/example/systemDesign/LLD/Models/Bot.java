package com.example.systemDesign.LLD.Models;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Bot extends Player {

    DIFFICULTY_LEVEL level;

    Bot( Symbol symbol) {
        super(symbol, PlayerType.BOT);
    }

    public Bot setDifficulty(DIFFICULTY_LEVEL level) {
        this.level = level;
        return this;
    }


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
