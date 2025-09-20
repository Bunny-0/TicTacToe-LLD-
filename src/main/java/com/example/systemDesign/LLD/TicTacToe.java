package com.example.systemDesign.LLD;

import com.example.systemDesign.LLD.Models.*;
import com.example.systemDesign.LLD.Strategies.OrderOneWinningStrategy;
import com.example.systemDesign.LLD.Strategies.WinningStrategy;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TicTacToe {

	public static void main(String[] args) {


		Player player1 = PlayerFactory.createPlayer('X', PlayerType.HUMAN_PLAYER);
		Player player2 = PlayerFactory.createPlayer('O', PlayerType.BOT);
		Bot bot = (Bot) player2;
		bot.setDifficulty(DIFFICULTY_LEVEL.EASY);


		Game game = Game.create().addPlayer(player1).addPlayer(player2).setDimension(3).build();
		while (game.getGameStatus() == GameStatus.IN_PROGRESS) {

			game.getBoard().displayBoard();
			int currentPlayerIndex = (game.getLastMovedPlayerIndex() + 1) % game.getPlayers().size();
			Player currentPlayer = game.getPlayers().get(currentPlayerIndex);
			Move move = currentPlayer.makeMove(game);

		}
		if (game.getGameStatus().equals(GameStatus.WIN)) {
			System.out.println("WINNER WINNER CHICKEN DINNER");
			game.getBoard().displayBoard();
		}

		if (game.getGameStatus().equals(GameStatus.DRAW)) {
			System.out.println("UH OH. Try AGain. No one won");
			game.getBoard().displayBoard();
		}

	}
}
