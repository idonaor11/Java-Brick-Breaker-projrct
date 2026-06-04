package utils;

import geometry.Point;

import java.util.Random;

/**
 * The utils.Velocity class represents the change in position on the x and y axes.
 * It is used to move objects like balls in a certain direction and speed.
 */
public class Velocity {
    private final double dx;  // change in x (horizontal movement)
    private final double dy;  // change in y (vertical movement)

    /**
     * Constructor for utils.Velocity.
     * @param dx change in x
     * @param dy change in y
     */
    public Velocity(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * @return the dx value (horizontal velocity)
     */
    public double getDx() {
        return dx;
    }

    /**
     * @return the dy value (vertical velocity)
     */
    public double getDy() {
        return dy;
    }

    /**
     * Applies this velocity to a given point.
     * @param p the point to move
     * @return a new point after applying the velocity
     */
    public Point applyToPoint(Point p) {
        double x = p.getX() + this.getDx();
        double y = p.getY() + this.getDy();
        return new Point(x, y);
    }

    /**
     * Creates a utils.Velocity from an angle and speed.
     * @param angle the direction in degrees (0 is up)
     * @param speed the speed of movement
     * @return a new utils.Velocity with calculated dx and dy
     */
    public static Velocity fromAngleAndSpeed(double angle, double speed) {
        double radiansAngle = Math.toRadians(angle); // convert angle to radians
        double dx = speed * Math.sin(radiansAngle);  // calculate dx
        double dy = -speed * Math.cos(radiansAngle); // calculate dy (negative because y grows downward)
        return new Velocity(dx, dy);
    }
    /**
     * Calculates the speed and velocity based on the ball radius.
     * @param radius the radius of the ball
     * @param rand Random object to generate random values
     * @return the velocity of the ball
     */
    public static Velocity randomSpeedAndVelocity(int radius, Random rand) {
        double speed;

        // Calculate speed based on size
        if (radius <= 5 && radius >= 1) {
            speed = 6 +  0.5 / radius;
        } else {
            speed = Math.max(1.0, 50.0 / radius);
        }
        // Random angle between 0 and 360 degrees
        double angle = rand.nextDouble() * 360;

        // Create velocity from angle and speed
        return Velocity.fromAngleAndSpeed(angle, speed);
    }
}

