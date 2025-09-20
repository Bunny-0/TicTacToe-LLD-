package com.example.systemDesign.LLD.Strategies;

import com.example.systemDesign.LLD.Models.Game;
import com.example.systemDesign.LLD.Models.Move;

public interface MovesStrategies {

    public Move makeMove(Game game);
}
