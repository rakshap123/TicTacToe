package Model;

import Exceptions.botCountException;
import Exceptions.playerCountException;
import Exceptions.uniqueSymbolException;
import Strategy.Winning.winningStrategy;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Game {
    private List<Player> players;
    private Board board;
    private Player winner;
    private List<Move> moves;
    private int nextPlayerIndex;
    private GameState gameState;
    public int dimension;
    private List<winningStrategy> winningStrategies;


    public List<Player> getPlayers() {
        return this.players;
    }

    public Board getBoard() {
        return this.board;
    }

    public Player getWinner() {
        return this.winner;
    }

    public List<Move> getMoves() {
        return this.moves;
    }

    public int getNextPlayerIndex() {
        return this.nextPlayerIndex;
    }

    public GameState getGameState() {
        return this.gameState;
    }

    public int getDimension() {
        return this.dimension;
    }

    public List<winningStrategy> getWinningStrategies() {
        return this.winningStrategies;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    public void setWinner(Player winner) {
        this.winner = winner;
    }

    public void setMoves(List<Move> moves) {
        this.moves = moves;
    }

    public void setNextPlayerIndex(int nextPlayerIndex) {
        this.nextPlayerIndex = nextPlayerIndex;
    }

    public void setGameState(GameState gameState) {
        this.gameState = gameState;
    }

    public void setDimension(int dimension) {
        this.dimension = dimension;
    }

    public void setWinningStrategies(List<winningStrategy> winningStrategies) {
        this.winningStrategies = winningStrategies;
    }

    public Game(List<Player> players, int dimension, List<winningStrategy> winningStrategies) {
        this.players = players;
        this.dimension = dimension;
        this.winningStrategies = winningStrategies;
        this.board = new Board(dimension);
        this.nextPlayerIndex = 0;
        this.gameState = GameState.IN_PROGRESS;
        this.moves = new ArrayList<>();
    }

    public static Builder getBuilder() {
        return new Builder();
    }
    public static class Builder {
        private int dimension;
        private List<winningStrategy> winningStrategies;
        private List<Player> players;

        public List<Player> getPlayers() {
            return players;
        }
        public Builder setPlayers(List<Player> players) {
            this.players = players;
            return this;
        }
        public int getDimension() {
            return dimension;
        }
        public Builder setDimension(int dimension) {
            this.dimension = dimension;
            return this;
        }
        public List<winningStrategy> getWinningStrategies() {
            return winningStrategies;
        }
        public Builder setWinningStrategy(List<winningStrategy> winningStrategies) {
            this.winningStrategies = winningStrategies;
            return this;
        }
        public Game build() throws uniqueSymbolException, playerCountException, botCountException {
            validate();
            return new Game(players,dimension,winningStrategies);
        }
        //TODO: TO MOVE THIS CODE TO  VALIDATECLASS
        public void validate() throws playerCountException, botCountException, uniqueSymbolException {
            validatePlayerCount();
            validateBotCount();
            validateUniqueSymbol();
        }
        public void validateBotCount() throws botCountException {
            int botCount=0;
            for(Player player : players){
                if(player.getPlayerType().equals(PlayerType.BOT)){
                    botCount++;
                }
            }
            if(botCount > 1){
                throw new botCountException();
            }
        }
        public void validatePlayerCount() throws playerCountException {
            if(players.size() != dimension-1){
                throw new playerCountException();
            }
        }
        public void validateUniqueSymbol() throws uniqueSymbolException {
            HashSet<Symbol> hs = new HashSet<>();
            for(Player player : players){
                if(hs.contains(player.getSymbol()))
                    throw new uniqueSymbolException();
                else
                    hs.add(player.getSymbol());
            }
        }
    }
    public void printBoard() {
        board.printBoard();
    }
    public void makeMove() {
        Player currentPlayer = players.get(nextPlayerIndex);
        Move move = currentPlayer.makeMove(board);
        if(!validateMove(move))
        {
            System.out.println("Invalid move. Please try again.");
            return;
        }
        int row = move.getCell().getRow();
        int column = move.getCell().getColumn();
        Cell cellToUpdate = board.getBoard().get(row).get(column);
        cellToUpdate.setState(CellState.FILLED);
        cellToUpdate.setPlayer(currentPlayer);
        Move finalMove=new Move(cellToUpdate,currentPlayer);
        moves.add(finalMove);
        //Check winner
        if(checkWinner(move))
        {
            gameState=GameState.WIN;
            winner=currentPlayer;
        }else if(moves.size() == board.getSize()*board.getSize())
        {
            gameState=GameState.DRAW;
        }
        // set nextplayer index
        nextPlayerIndex++;
        nextPlayerIndex %= players.size();


    }
    public boolean validateMove(Move move)
    {
     int row = move.getCell().getRow();
     int column = move.getCell().getColumn();
     if(row>= board.getSize() || column>= board.getSize())
     {
         return false;
     }
     if(!board.getBoard().get(row).get(column).getState().equals(CellState.EMPTY))
     {
         return false;
     }
     return true;
    }
    private boolean checkWinner(Move move)
    {
        for(winningStrategy strategy : winningStrategies){
            if(strategy.checkWinner(move,board))
                return true;
        }
        return false;
    }

}
