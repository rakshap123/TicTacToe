package Strategy.Bot;

import Model.BotDifficulty;

public class botPlayingFactory {
    public static botPlayingStrategy getStrategy(BotDifficulty difficulty) {
        if (difficulty == BotDifficulty.HARD) {
            return new hardBotPlayingStrategy();
        }
        else if (difficulty == BotDifficulty.MEDIUM) {
            return new mediumBotPlayingStrategy();
        }
        else {
            return new easyBotPlayingStrategy();
        }
    }
}
