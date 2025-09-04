import Controller.GameController;
import Exceptions.botCountException;
import Exceptions.playerCountException;
import Exceptions.uniqueSymbolException;
import Model.*;
import Strategy.Winning.colWinningStrategy;
import Strategy.Winning.diagonalWinningStrategy;
import Strategy.Winning.rowWinningStrategy;
import Strategy.Winning.winningStrategy;

import java.util.ArrayList;
import java.util.List;

public class Client {
    public static void main(String[] args) throws uniqueSymbolException, playerCountException, botCountException {
        GameController gameController = new GameController();
        int dimension = 3;
        List<Player> players = new ArrayList<>();
        players.add(
                new Player(1L,"Raksha",new Symbol('X'), PlayerType.HUMAN)
        );
        players.add(
                new Bot(2L,new Symbol('O'),"Sidd", BotDifficulty.EASY)
        );
        List<winningStrategy> winningStrategies = new ArrayList<>();
        winningStrategies.add(new colWinningStrategy());
        winningStrategies.add(new rowWinningStrategy());
        winningStrategies.add(new diagonalWinningStrategy());
        Game game = gameController.startGame(players,dimension,winningStrategies);
        while(gameController.checkGameStatus(game).equals(GameState.IN_PROGRESS))
        {
            gameController.printBoard(game);
            gameController.makeMove(game);
        }
        System.out.println("Game ended");
        gameController.printBoard(game);
        if(gameController.checkGameStatus(game).equals(GameState.WIN))
        {
            Player player = gameController.checkWinner(game);
            System.out.println("Player "+player.getName()+" wins!");
        }
        else if(gameController.checkGameStatus(game).equals(GameState.DRAW))
        {
            System.out.println("Game has Drawn");
        }
    }
}
