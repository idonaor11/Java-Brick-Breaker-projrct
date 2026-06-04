package geometry;

/**
 * Represents a point, the x,y values.
 */
public class Point {
    private final double x;
    private final double y;

    /**
     * Constructs a point with given x and y coordinates.
     * @param x The x-coordinate.
     * @param y The y-coordinate.
     */
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }
    /**
     * calculates the distance between two points.
     * @param other The other point.
     * @return The Euclidean distance between the two points.
     */
    public double distance(Point other) {
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
    /**
     * checks if this point is equal to other point.
     * @param other The other point.
     * @return True if both points have the same coordinates, false otherwise.
     */
    public boolean equals(Point other) {
        return Double.compare(this.x, other.x) == 0 && Double.compare(this.y, other.y) == 0;
    }

    /**
     * returns the x value of the point.
     * @return The x-coordinate.
     */
    public double getX() {
        return x;
    }

    /**
     * returns the y value of the point.
     * @return The y-coordinate.
     */
    public double getY() {
        return y;
    }

}
