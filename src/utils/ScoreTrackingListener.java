package utils;

import game.Counter;
import sprites.Ball;
import sprites.Block;

/**
 * ScoreTrackingListener to update this counter when blocks are being hit and removed.
 * removing a block is worth 5 points. Clearing an entire level is worth another 100 points.
 */
public class ScoreTrackingListener implements HitListener {
    private final Counter currentScore;
    /**
     * Constructs a ScoreTrackingListener with a score counter.
     * @param scoreCounter the counter tracking the current score
     */
    public ScoreTrackingListener(Counter scoreCounter) {
        this.currentScore = scoreCounter;
    }

    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        currentScore.increase(5);
    }
}
