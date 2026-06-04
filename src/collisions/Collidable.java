package collisions;

import geometry.Point;
import geometry.Rectangle;
import sprites.Ball;
import utils.Velocity;

/**
 * It defines the basic behavior required for collision detection
 * and response.
 */
public interface Collidable {

    /**
     * Returns the "collision shape" of the object.
     * In this case, it is a rectangle representing the area that can be collided with.
     * @return the collision rectangle of the object.
     */
    Rectangle getCollisionRectangle();

    /**
     * Notifies the object that it has been hit at a specific collision point,
     * with a given velocity.
     * The object should return the new velocity expected after the hit,
     * based on the impact direction.
     * @param collisionPoint the point at which the collision occurred.
     * @param currentVelocity the current velocity of the object that hit this.
     * @param hitter the ball that hit the object.
     * @return the new velocity after the hit.
     */
    Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity);

    /**
     * Returns the object color.
     * if the object is instance of block return his color, else return null.
     * to make sure that if a ball hits block and only block the ball change his color.
     * @return Color the block color or null.
     */
    java.awt.Color getColor();
}
