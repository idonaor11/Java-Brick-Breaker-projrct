package collisions;

import geometry.Point;

/**
 * collisions.CollisionInfo holds the information about a collision:
 * the collision point and the object involved.
 */
public class CollisionInfo {
    private final Point collisionPoint;
    private final Collidable collisionObject;
    /**
     * Constructs a collisions.CollisionInfo object with the given point and object.
     * @param collisionPoint  the point at which the collision occurs.
     * @param collisionObject the object involved in the collision.
     */
    public CollisionInfo(Point collisionPoint, Collidable collisionObject) {
        this.collisionPoint = collisionPoint;
        this.collisionObject = collisionObject;
    }
    /**
     * @return the point at which the collision occurs.
     */
    public Point collisionPoint() {
        return this.collisionPoint;
    }

    /**
     * @return the object involved in the collision.
     */
    public Collidable collisionObject() {
        return this.collisionObject;
    }
}

