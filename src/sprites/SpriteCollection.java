package sprites;

import biuoop.DrawSurface;
/**
 * The sprites.SpriteCollection class holds a list of sprites.Sprite objects.
 * It is responsible for calling drawOn and timePassed on all the sprites.
 */
public class SpriteCollection {
    private final java.util.List<Sprite> sprites;
    /**
     * Constructs spirits with an empty list of spirits.
     */
    public SpriteCollection() {
        this.sprites = new java.util.ArrayList<>();
    }
    /**
     * Adds the given spirit to the spirits array list.
     * @param s the Spirit to add.
     */
    public void addSprite(Sprite s) {
        sprites.add(s);
    }
    /**
     * Removes the given spirit to the spirits array list.
     * @param s the Spirit to remove.
     */
    public void removeSprite(Sprite s) {
        sprites.remove(s);
    }
    /**
     * call timePassed() on all sprites.
     */
    public void notifyAllTimePassed() {
        for (Sprite s : new java.util.ArrayList<>(sprites)) {
            s.timePassed();
        }
    }
    /**
    * call drawOn(d) on all sprites.
     * @param d draw on given draw surface.
    * */
    public void drawAllOn(DrawSurface d) {
        for (Sprite s : new java.util.ArrayList<>(sprites)) {
            s.drawOn(d);
        }
    }
}
