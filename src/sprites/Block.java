package sprites;

import biuoop.DrawSurface;
import game.Game;
import geometry.Point;
import utils.HitListener;
import utils.HitNotifier;
import utils.Velocity;
import collisions.Collidable;
import geometry.Rectangle;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * The sprites.Block class represents a rectangular block in the game.
 * A block is both a collisions.Collidable and a sprites.Sprite.
 * It can be drawn on screen, can be hit by a ball, and can notify the game to add itself.
 */
public class Block implements Collidable, Sprite, HitNotifier {
    private final Rectangle rectangle;
    private final Color color;
    private final List<HitListener> hitListeners;
    private boolean isBackgroundOnly = false;
    /**
     * Constructs a block with the given rectangle.
     * @param rectangle the rectangle shape of the block.
     * @param color the rectangle color.
     */
    public Block(Rectangle rectangle, Color color) {
        this.rectangle = rectangle;
        this.color = color;
        this.hitListeners = new ArrayList<>();
    }
    /**
     * Constructs a block with the given point, width and height.
     * @param point the rectangle top left point.
     * @param i the rectangle width.
     * @param i1 the rectangle height.
     * @param color the rectangle color.
     */
    public Block(Point point, int i, int i1, Color color) {
        this.color = color;
        this.rectangle = new Rectangle(point, i, i1);
        this.hitListeners = new ArrayList<>();
    }

    @Override
    public Rectangle getCollisionRectangle() {
        return this.rectangle;
    }

    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        if (!this.ballColorMatch(hitter)) {
            this.notifyHit(hitter);
        }
        double dx = currentVelocity.getDx();
        double dy = currentVelocity.getDy();
        double leftX = rectangle.getUpperLeft().getX();
        double topY = rectangle.getUpperLeft().getY();
        double rightX = leftX + rectangle.getWidth();
        double bottomY = topY + rectangle.getHeight();
        boolean hitVertical = Math.abs(collisionPoint.getX() - leftX) < 1
                || Math.abs(collisionPoint.getX() - rightX) < 1;
        boolean hitHorizontal = Math.abs(collisionPoint.getY() - topY) < 1
                || Math.abs(collisionPoint.getY() - bottomY) < 1;
        if (hitVertical) {
            dx = -dx;
        }
        if (hitHorizontal) {
            dy = -dy;
        }
        return new Velocity(dx, dy);
    }

    @Override
    public void drawOn(DrawSurface surface) {
        Point upperLeft = this.rectangle.getUpperLeft();
        int x = (int) upperLeft.getX();
        int y = (int) upperLeft.getY();
        int width = (int) this.rectangle.getWidth();
        int height = (int) this.rectangle.getHeight();
        surface.setColor(color);
        surface.fillRectangle(x, y, width, height);
        if (!this.isBackgroundOnly) {
            surface.setColor(Color.BLACK);
            surface.drawRectangle(x, y, width, height);
        }
    }
    @Override
    public  void timePassed() {

    }
    /**
     * Adds the block to the given game.
     * Registers the block as both a sprites.Sprite and a collisions.Collidable.
     * @param g the game to add the block to.
     */
    public void addToGame(Game g) {
        g.addSprite(this);
        g.addCollidable(this);
    }
    /**
     * Adds this block to the game as a background only (non-collidable).
     * @param g the game to add to.
     */
    public void addToGameAsBackgroundOnly(Game g) {
        g.addSprite(this);
        isBackgroundOnly = true;
    }
    /**
     * Check if hit ball color equal to block color.
     * @param ball the ball that hit the block.
     * @return true if same color, false otherwise.
     */
    public boolean ballColorMatch(Ball ball) {
        return this.color.equals(ball.getColor());
    }
    /**
     * Remove block from game.
     * @param game remove the block from the given game.
     */
    public void removeFromGame(Game game) {
       game.removeCollidable(this);
       game.removeSprite(this);
    }

    @Override
    public void addHitListener(HitListener hl) {
        this.hitListeners.add(hl);
    }

    @Override
    public void removeHitListener(HitListener hl) {
        this.hitListeners.remove(hl);
    }
    private void notifyHit(Ball hitter) {
        // Make a copy of the hitListeners before iterating over them.
        List<HitListener> listeners = new ArrayList<>(this.hitListeners);
        // Notify all listeners about a hit event:
        for (HitListener hl : listeners) {
            hl.hitEvent(this, hitter);
        }
    }

    @Override
    public Color getColor() {
        return color;
    }
}
