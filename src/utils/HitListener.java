package utils;

import sprites.Ball;
import sprites.Block;

/**
 * utils.HitListener objects are notified when a block is hit.
 */
public interface HitListener {

    /**
     * Called when a block is hit by a ball.
     * @param beingHit the block that was hit
     * @param hitter the ball that hit the block
     */
    void hitEvent(Block beingHit, Ball hitter);
}

