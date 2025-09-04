package Model;

import Strategy.Bot.botPlayingStrategy;
import Strategy.Bot.botPlayingFactory;
public class Bot extends Player{
    private BotDifficulty difficulty;
    private botPlayingStrategy botPlayingStrategy;
    public Bot(Long id, Symbol symbol, String name,BotDifficulty difficulty)
    {
        super(id,name,symbol,PlayerType.BOT);
        this.difficulty = difficulty;
        this.botPlayingStrategy = botPlayingFactory
                .getStrategy(difficulty);
    }
    public Move makeMove(Board board){
        Move move=botPlayingStrategy.makeMove(board);
        move.setPlayer(this);
        return move;
    }
}
