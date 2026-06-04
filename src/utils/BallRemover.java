
package utils;

import game.Counter;
import game.Game;
import sprites.Ball;
import sprites.Block;

/**
 * a utils.BallRemover is in charge of removing balls from the game, as well as keeping count.
 * of the number of balls that remain.
 */
public class BallRemover implements HitListener {
    private final Game game;
    private final Counter remainingBalls;

    /**
     * The contracture.
     * @param game the game environment.
     * @param remainingBalls how much blocks left.
     */
    public BallRemover(Game game, Counter remainingBalls) {
        this.game = game;
        this.remainingBalls = remainingBalls;
    }

    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        hitter.removeFromGame(game);
        remainingBalls.decrease(1);
    }
}
