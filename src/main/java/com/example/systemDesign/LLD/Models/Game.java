package com.example.systemDesign.LLD.Models;

import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
public class Game {

    @OneToOne
    Board board;

    @OneToMany
    List<Player> players;
    Player Winner;
    GameStatus gameStatus;
    int lastMovedPlayerIndex;
    public static Builder create() {
        return new Builder();
    }


    public static class Builder{

        private List<Player> players;
        private int dimension;

        public Builder addPlayer(Player player){
            players.add(player);
            return this;
        }
        public Builder setDimension(int dimension){
            this.dimension=dimension;
            return this;
        }

        public Game build(){

            Game game=new Game();
            game.board=new Board(dimension);
            game.players=players;
            game.gameStatus=GameStatus.IN_PROGRESS;
            return game;
        }

    }

}
