package com.example.systemDesign.LLD.Strategies;

import com.example.systemDesign.LLD.Models.*;

import java.util.Scanner;

public class HumanMoveStrategy implements MovesStrategies {



    @Override
    public Move makeMove(Game game) {

        Scanner sc=new Scanner(System.in);

        Cell c[][]= game.getBoard().getCells();

        System.out.println("Current Board");
        System.out.println("-------------");
        for(int i=0;i<c.length;i++){
            for(int j=0;j<c[0].length;j++){
                if(c[i][j].getSymbol()==null){
                    System.out.print("_ ");
                }else{
                    System.out.print(c[i][j].getSymbol().toString()+" ");
                }
            }
            System.out.println();
        }

        System.out.println("Enter the row");

        int row=sc.nextInt();
        System.out.println("Enter the col");
        int col=sc.nextInt();

        Move move=new Move();
        move.setCell(c[row-1][col-1]);
        int lastMovedPlayerIndex=(game.getLastMovedPlayerIndex()+1)%game.getPlayers().size();
        Player p=game.getPlayers().get(lastMovedPlayerIndex);
        move.setPlayer(p);
        move.setSymbol(p.getSymbol());
        WinningStrategy ws=new OrderOneWinningStrategy();
        ws.checkIfWon(game ,game.getBoard(),p,move.getCell());
        return move;
    }
}
