package sprites;

import biuoop.DrawSurface;
import game.Counter;

/**
 * The ScoreIndicator class is a sprite that displays the player's current score
 * on the top of the game screen.
 */
public class ScoreIndicator implements Sprite {
    private final Counter score;
    /**
     * Constructs a ScoreIndicator with the given score counter.
     * @param scoreCounter the Counter object that holds the current score value
     */
    public ScoreIndicator(Counter scoreCounter) {
        this.score = scoreCounter;
    }

    @Override
    public void drawOn(DrawSurface d) {
        d.setColor(java.awt.Color.BLACK);
        d.drawText(370, 15, "Score: " + score.getValue(), 15);
    }
    @Override
    public void timePassed() {
    }
}
