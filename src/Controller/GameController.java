package Controller;

import Exceptions.botCountException;
import Exceptions.playerCountException;
import Exceptions.uniqueSymbolException;
import Model.Game;
import Model.GameState;
import Model.Player;
import Strategy.Winning.winningStrategy;

import java.util.List;

public class GameController {
    public Game startGame(List<Player> players, int dimension, List<winningStrategy> winningStrategies) throws uniqueSymbolException, playerCountException, botCountException {
        return Game.getBuilder()
                .setDimension(dimension)
                .setPlayers(players)
                .setWinningStrategy(winningStrategies)
                .build();
    }
    public void makeMove(Game game){
        game.makeMove();
    }
    public void printBoard(Game game){
        game.printBoard();
    }
    public GameState checkGameStatus(Game game){
       return game.getGameState();
    }
    public Player checkWinner(Game game){
        return game.getWinner();
    }

}
