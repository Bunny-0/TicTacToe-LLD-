package com.example.systemDesign.LLD.Strategies;

import com.example.systemDesign.LLD.Models.Board;
import com.example.systemDesign.LLD.Models.Cell;
import com.example.systemDesign.LLD.Models.Game;
import com.example.systemDesign.LLD.Models.Player;

public interface WinningStrategy {


    boolean checkIfWon(Game game,Board board, Player player, Cell moveCell);
}
