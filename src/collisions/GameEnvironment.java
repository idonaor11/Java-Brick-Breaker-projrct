package collisions;

import geometry.Line;
import geometry.Point;

/**
 * The collisions.GameEnvironment class represents the environment in which a game is running.
 * It maintains a list of collisions.Collidable objects and is used to check for possible collisions
 * between a moving object and these collidables.
 */
public class GameEnvironment {
    private final java.util.List<Collidable> collidables;
    /**
     * Constructs a new collisions.GameEnvironment with an empty list of collidables.
     */
    public GameEnvironment() {
        this.collidables = new java.util.ArrayList<>();
    }

    /**
     * Adds the given collidable to the environment.
     * @param c the collisions.Collidable object to add to the environment.
     */
    public void addCollidable(Collidable c) {
        collidables.add(c);
    }
    /**
     * Removes the given collidable to the environment.
     * @param c the collisions.Collidable object to remove to the environment.
     */
    public void removeCollidable(Collidable c) {
        collidables.remove(c);
    }

    /**
     * Checks if a moving object, following the given trajectory, will collide
     * with any of the collidables in the environment.
     * If so, returns information about the closest such collision.
     * If not, returns null.
     * @param trajectory the movement path of the object.
     * @return collisions.CollisionInfo object about the closest collision, or null if no collision occurs.
     */
    public CollisionInfo getClosestCollision(Line trajectory) {
        Point closestPoint = null;
        Collidable closestObject = null;
        double closestDistance = Double.MAX_VALUE;
        for (Collidable collidable : new java.util.ArrayList<>(collidables)) {
            Point intercept = trajectory.closestIntersectionToStartOfLine(collidable.getCollisionRectangle());
            if (intercept != null) {
                double dis = trajectory.start().distance(intercept);
                if (dis < closestDistance) {
                    closestDistance = dis;
                    closestObject = collidable;
                    closestPoint = intercept;
                }
            }
        }
        if (closestPoint == null) {
            return null;
        }
        return new CollisionInfo(closestPoint, closestObject);
    }
}
