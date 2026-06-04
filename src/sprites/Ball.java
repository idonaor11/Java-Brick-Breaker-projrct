package sprites;

import biuoop.DrawSurface;
import game.Game;
import geometry.Line;
import geometry.Point;
import utils.Velocity;
import collisions.GameEnvironment;
import collisions.CollisionInfo;
import collisions.Collidable;


import java.awt.Color;

/**
 * sprites.Ball class represents a ball with position, radius, color, and velocity.
 */
public class Ball implements Sprite {
    private Point center;
    private final int radius;
    private Color color;
    private Velocity velocity;
    private GameEnvironment gameEnvironment;

    /**
     * Constructor with center point, radius, and color.
     * @param center The center point of the ball.
     * @param r The radius of the ball.
     * @param color The color of the ball.
     */
    public Ball(Point center, int r, java.awt.Color color) {
        this.center = center;
        this.radius = r;
        this.color = color;
    }

    /**
     * Constructor with x, y coordinates, radius, and color.
     * @param x The x-coordinate of the ball's center.
     * @param y The y-coordinate of the ball's center.
     * @param r The radius of the ball.
     * @param color The color of the ball.
     */
    public Ball(int x, int y, int r, java.awt.Color color) {
        this.center = new Point(x, y);
        this.radius = r;
        this.color = color;
    }

    /**
     * Sets the ball's velocity.
     * @param v The velocity to set for the ball.
     */
    public void setVelocity(Velocity v) {
        this.velocity = v;
    }

    /**
     * Sets the ball's velocity with dx, dy values.
     * @param dx The change in x-direction.
     * @param dy The change in y-direction.
     */
    public void setVelocity(double dx, double dy) {
        this.velocity = new Velocity(dx, dy);
    }

    /**
     * Gets the x-coordinate of the ball's center.
     * @return The x-coordinate of the ball's center.
     */
    public int getX() {
        return (int) this.center.getX();
    }

    /**
     * Gets the y-coordinate of the ball's center.
     * @return The y-coordinate of the ball's center.
     */
    public int getY() {
        return (int) this.center.getY();
    }

    /**
     * Gets the ball's radius.
     * @return The radius of the ball.
     */
    public int getSize() {
        return this.radius;
    }

    /**
     * Gets the ball's color.
     * @return The color of the ball.
     */
    public java.awt.Color getColor() {
        return this.color;
    }

    /**
     * When the ball hits some different color block.
     * the ball change his color to the block color.
     * @param color the block color.
     */
    public void setColor(java.awt.Color color) {
        this.color = color;
    }

    @Override
    public void drawOn(DrawSurface surface) {
        surface.setColor(this.color);
        surface.fillCircle(getX(), getY(), this.radius);
    }
    @Override
    public void timePassed() {
        this.moveOneStep();
    }

    /**
     * Gets the ball's velocity.
     * @return The velocity of the ball.
     */
    public Velocity getVelocity() {
        return this.velocity;
    }
    /**
     * Sets the game environment the ball will interact with.
     * @param environment the game environment
     */
    public void setGameEnvironment(GameEnvironment environment) {
        this.gameEnvironment = environment;
    }
    /**
     * Moves the ball one step according to its velocity, checking for collisions.
     * If a collision occurs, the velocity is updated based on the hit object.
     */
    public void moveOneStep() {
        if (this.velocity == null) {
            return;
        }
        double nextX = this.center.getX() + this.velocity.getDx();
        double nextY = this.center.getY() + this.velocity.getDy();
        int screenWidth = 800;
        int borderWidth = 30, borderHeight = 53;

        if (nextX - radius - borderWidth < 0 || nextX + radius + borderWidth > screenWidth) {
            this.velocity = new Velocity(-this.velocity.getDx(), this.velocity.getDy());
        }
        if (nextY - radius - borderHeight < 0) {
            this.velocity = new Velocity(this.velocity.getDx(), -this.velocity.getDy());
        }
        Point end = this.velocity.applyToPoint(this.center);
        Line trajectory = new Line(this.center, end);
         if (this.gameEnvironment == null) {
             this.center = this.velocity.applyToPoint(this.center);
             return;
         }
        CollisionInfo col = this.gameEnvironment.getClosestCollision(trajectory);
        if (col == null) {
            //move freely
            this.center = end;
        } else {
            // Collision detected
            Point colPoint = col.collisionPoint();
            Collidable object = col.collisionObject();
            // Calculate normalized direction vector
            double dx = this.velocity.getDx();
            double dy = this.velocity.getDy();
            double norm = Math.sqrt(dx * dx + dy * dy);
            double unitDx = dx / norm;
            double unitDy = dy / norm;

            // Move slightly before the collision point
            double epsilon = 0.01; // small offset
            double x = colPoint.getX() - unitDx * epsilon;
            double y = colPoint.getY() - unitDy * epsilon;
            this.center = new Point(x, y);

            // Notify the object and update velocity
            this.velocity = object.hit(this, colPoint, this.velocity);
            if (object.getColor() != null) {
                this.setColor(object.getColor());
            }
        }
    }


    /**
     * Sets the ball's center point.
     * @param newCenter The new center point of the ball.
     */
    public void setCenter(Point newCenter) {
        this.center = newCenter;
    }

    /**
     * Gets the ball's center point.
     * @return The center point of the ball.
     */
    public Point getCenter() {
        return this.center;
    }
    /**
     * Adds the ball to the given game, Registers the ball as a sprites.Sprite.
     * @param g the game to add the ball to.
     */
    public void addToGame(Game g) {
        g.addSprite(this);
    }
    /**
     * Remove ball from game.
     * @param game remove the ball from the given game.
     */
    public void removeFromGame(Game game) {
        game.removeSprite(this);
    }

}

