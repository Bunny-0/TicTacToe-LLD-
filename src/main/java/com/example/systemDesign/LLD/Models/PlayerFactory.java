package com.example.systemDesign.LLD.Models;

public class PlayerFactory {

public static Player createPlayer( Character symbol, PlayerType type) {
    Symbol symbol1= new Symbol(symbol);
        if (type == PlayerType.HUMAN_PLAYER) {
            return new HumanPlayer(symbol1);
        } else if (type == PlayerType.BOT) {
            return new Bot(symbol1);
        }
        return null;
    }
}
