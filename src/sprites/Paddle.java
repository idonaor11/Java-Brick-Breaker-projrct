package sprites;

import biuoop.DrawSurface;
import biuoop.KeyboardSensor;
import game.Game;
import utils.Velocity;
import collisions.Collidable;
import geometry.Rectangle;
import geometry.Point;
import java.awt.Color;
/**
 * The sprites.Paddle class represents the player-controlled paddle in the game.
 * It implements both sprites.Sprite and collisions.Collidable interfaces, allowing it to
 * be drawn on the screen and respond to collisions.
 */
public class Paddle implements Sprite, Collidable {
    private final KeyboardSensor keyboard;
    private Rectangle rectangle;
    private final int speed = 6;
    private static final int WIDTH = 800;
    private static final int BORD = 30;
    /**
     * Constructs.
     * @param keyboard  the keyboard sensor.
     * @param rectangle the rectangle representing the paddle's shape and position.
     */
    public Paddle(KeyboardSensor keyboard, Rectangle rectangle) {
        this.keyboard = keyboard;
        this.rectangle = rectangle;
    }
    /**
     * Moves the paddle to the left by a fixed speed, unless at left boundary.
     * If the paddle reaches the left boundary, it wraps to the right side.
     */
    public void moveLeft() {
        double x = this.rectangle.getUpperLeft().getX() - speed;
        double y = this.rectangle.getUpperLeft().getY();
        if (x < BORD) {
            x = WIDTH - BORD - this.rectangle.getWidth();
        }
        this.rectangle = new Rectangle(new Point(x, y), this.rectangle.getWidth(), this.rectangle.getHeight());
    }
    /**
     * Moves the paddle to the right by a fixed speed, unless at right boundary.
     * If the paddle reaches the right boundary, it wraps to the left side.
     */
    public void moveRight() {
        double x = this.rectangle.getUpperLeft().getX() + speed;
        double y = this.rectangle.getUpperLeft().getY();
        if (x + this.rectangle.getWidth() > WIDTH - BORD) {
            x = BORD;
        }
        this.rectangle = new Rectangle(new Point(x, y), this.rectangle.getWidth(), this.rectangle.getHeight());
    }

    /**
     * Notifies the paddle that time has passed.
     * Responds to keyboard input to move left or right.
     */
    @Override
    public void timePassed() {
        if (keyboard.isPressed(KeyboardSensor.LEFT_KEY)) {
            moveLeft();
        }
        if (keyboard.isPressed(KeyboardSensor.RIGHT_KEY)) {
            moveRight();
        }
    }

    /**
     * Draws the paddle on the given DrawSurface.
     * @param d the surface to draw the paddle on.
     */
    @Override
    public void drawOn(DrawSurface d) {
        d.setColor(Color.YELLOW);
        Point topLeft = this.rectangle.getUpperLeft();
        double x = topLeft.getX();
        double y = topLeft.getY();
        d.fillRectangle((int) x, (int) y, (int) this.rectangle.getWidth(), (int) this.rectangle.getHeight());
        d.setColor(Color.BLACK);
        d.drawRectangle((int) x, (int) y, (int) this.rectangle.getWidth(), (int) this.rectangle.getHeight());
    }

    /**
     * Returns the collision rectangle of the paddle.
     * @return the rectangle representing the paddle.
     */
    @Override
    public Rectangle getCollisionRectangle() {
        return this.rectangle;
    }

    /**
     * Notifies the paddle of a collision and returns the new velocity of the ball.
     * The top of the paddle is divided into 5 regions that change the angle of the bounce.
     * If the collision is on the sides, the horizontal direction is reversed.
     *
     * @param collisionPoint  the point at which the collision occurred.
     * @param currentVelocity the velocity of the ball before the hit.
     * @return the new velocity after the collision.
     */
    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        double currentSpeed = Math.sqrt(
                currentVelocity.getDx() * currentVelocity.getDx() + currentVelocity.getDy() * currentVelocity.getDy());
        double dx = currentVelocity.getDx();
        double dy = currentVelocity.getDy();
        double paddleX = rectangle.getUpperLeft().getX();
        double paddleY = rectangle.getUpperLeft().getY();
        double paddleWidth = rectangle.getWidth();
        double collisionX = collisionPoint.getX();
        double collisionY = collisionPoint.getY();
        boolean hitTop = Math.abs(collisionY - paddleY) <= 1;
        boolean hitLeft = Math.abs(collisionX - paddleX) <= 1;
        boolean hitRight = Math.abs(collisionX - (paddleX + paddleWidth)) <= 1;
        // Handle top hit
        if (hitTop) {
            double sectionWidth = paddleWidth / 5;
            int section = (int) ((collisionX - paddleX) / sectionWidth) + 1;
            section = Math.min(section, 5);
            return switch (section) {
                case 1 -> Velocity.fromAngleAndSpeed(300, currentSpeed);
                case 2 -> Velocity.fromAngleAndSpeed(330, currentSpeed);
                case 4 -> Velocity.fromAngleAndSpeed(30, currentSpeed);
                case 5 -> Velocity.fromAngleAndSpeed(60, currentSpeed);
                default -> new Velocity(dx, -dy);
            };
        }
        // Block paddle side entry
        if (hitLeft && dx > 0) {
            return new Velocity(-dx, dy);
        }
        if (hitRight && dx < 0) {
            return new Velocity(-dx, dy);
        }
        return currentVelocity;
    }
    @Override
    public Color getColor() {
        return null;
    }
    /**
     * Adds the paddle to the game as both a sprite and a collidable object.
     * @param g the game to add the paddle to.
     */
    public void addToGame(Game g) {
        g.addSprite(this);
        g.addCollidable(this);
    }
}