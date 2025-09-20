package com.example.systemDesign.LLD.Strategies;

import com.example.systemDesign.LLD.Models.*;

import java.util.HashMap;
import java.util.Map;

public class OrderOneWinningStrategy implements WinningStrategy{

    Map<Integer, Map<Character,Integer>> rows=new HashMap<>();
    Map<Integer, Map<Character,Integer>> cols=new HashMap<>();


    @Override
    public  boolean checkIfWon(Game game, Board board, Player player, Cell moveCell) {

        Cell[][] cells= board.getCells();
        int row = moveCell.getRow();
        int col = moveCell.getCol();
        Symbol symbol=player.getSymbol();
        int dimension= board.getDimensions();

        for(int i=0;i< cells.length;i++){

            if(rows.get(i)==null){
                Map<Character,Integer> map=new HashMap<>();
                map.put(player.getSymbol().getCh(),1);
                rows.put(i,map);
            }else{
                Map<Character,Integer> map=rows.get(i);
                map.put(player.getSymbol().getCh(),map.getOrDefault(player.getSymbol().getCh(),0)+1);
                rows.put(i,map);
                if(map.get(player.getSymbol().getCh())==dimension){
                    game.setGameStatus(GameStatus.WIN);
                    return true;
                }
            }
            if(cols.get(i)==null){
                Map<Character,Integer> map=new HashMap<>();
                map.put(player.getSymbol().getCh(),1);
                cols.put(i,map);

        }else {
                Map<Character,Integer> map=cols.get(i);
                map.put(player.getSymbol().getCh(),map.getOrDefault(player.getSymbol().getCh(),0)+1);
                cols.put(i,map);
                if(map.get(player.getSymbol().getCh())==dimension){
                    game.setGameStatus(GameStatus.WIN);
                    return true;
                }
            }

        }
        return false;


    }
}
