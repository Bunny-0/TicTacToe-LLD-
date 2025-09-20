
package com.example.systemDesign.LLD.Models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class Player {

    Symbol symbol;
    PlayerType playerType;

    String name;

    public Player(Symbol symbol, PlayerType playerType, String name) {
        this.symbol = symbol;
        this.playerType = playerType;
        this.name = name;
    }
    public Player(Symbol symbol, PlayerType playerType) {
        this.symbol = symbol;
        this.playerType = playerType;
    }


    public abstract Move makeMove(Game game);


}
