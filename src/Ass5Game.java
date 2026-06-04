
import game.Game;

/**
 * It creates a game.Game object, initializes the game setup with blocks, balls,
 * and paddle, and starts the game loop.
 */
public class Ass5Game {
    /**
     * The main method that creates, initializes, and runs the game.
     * @param args not used
     */
    public static void main(String[] args) {
        Game game = new Game();
        game.initialize();
        game.run();
    }
}

