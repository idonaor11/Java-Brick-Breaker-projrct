package sprites;

import biuoop.DrawSurface;

/**
 * The sprites.Sprite interface represents objects that can be drawn on the screen and
 * notified when time passes.
 */
public interface Sprite {
    /**
     * Draw the sprite to the given drawing surface.
     * @param d the DrawSurface to draw the sprite on.
     */
    void drawOn(DrawSurface d);

    /**
     * Notify the sprite that time has passed, so it can update its state.
     */
    void timePassed();
}

