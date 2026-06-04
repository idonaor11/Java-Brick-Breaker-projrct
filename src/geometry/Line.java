package geometry;

import biuoop.DrawSurface;
import java.awt.Color;

import game.Game;
import sprites.Sprite;

/**
 * The geometry.Line class represents a line segment in a 2D space.
 * It provides methods to calculate length, midpoint, and intersections.
 */
public class Line implements Sprite {

    static final double COMPARISON_THRESHOLD = 0.00001;
    private final Point start;
    private final Point end;

    /**
     * Constructs a line with two given points.
     * @param start The starting point of the line.
     * @param end   The ending point of the line.
     */
    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    /**
     * Constructs a line given the coordinates of its endpoints.
     *
     * @param x1 The x-coordinate of the first point.
     * @param y1 The y-coordinate of the first point.
     * @param x2 The x-coordinate of the second point.
     * @param y2 The y-coordinate of the second point.
     */
    public Line(double x1, double y1, double x2, double y2) {
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }

    /**
     * Returns the length of the line.
     *
     * @return The distance between the start and end points.
     */
    public double length() {
        return start.distance(end);
    }

    /**
     * Returns the middle point of the line.
     *
     * @return The midpoint of the line.
     */
    public Point middle() {
        double midX = (start.getX() + end.getX()) / 2;
        double midY = (start.getY() + end.getY()) / 2;
        return new Point(midX, midY);
    }

    /**
     * Returns the starting point of the line.
     *
     * @return The start point.
     */
    public Point start() {
        return this.start;
    }

    /**
     * Returns the ending point of the line.
     *
     * @return The end point.
     */
    public Point end() {
        return this.end;
    }

    /**
     * Checks if this line intersects with another line.
     *
     * @param other The other line to check for intersection.
     * @return true if the lines intersect, false otherwise.
     */
    public boolean isIntersecting(Line other) {

        // check determinant value
        double determinant = determinantValue(other);
        // if determinant is zero, lines are parallel or coincident
        if (Math.abs(determinant) < COMPARISON_THRESHOLD) {
            // check if the lines are coincident (overlapping)
            double cross1 = calculateCrossProduct(this.start, this.end, other.start);
            double cross2 = calculateCrossProduct(this.start, this.end, other.end);

            // if both cross products are 0, the lines are same line
            if (Math.abs(cross1) < COMPARISON_THRESHOLD
                    && Math.abs(cross2) < COMPARISON_THRESHOLD) {
                return isPointOnLine(this, other.start.getX(), other.start.getY())
                        || isPointOnLine(this, other.end.getX(), other.end.getY());
            }
            return false;
        }
        // if determinant is not zero, check if the lines intersect
        return intersectionWith(other) != null;
    }

    // calculate the determinant value
    private double determinantValue(Line other) {
        return (this.start.getX() - this.end.getX()) * (other.start.getY() - other.end.getY())
                - (this.start.getY() - this.end.getY()) * (other.start.getX() - other.end.getX());
    }

    /**
     * Calculates the cross product of vectors p1p2 and p1p3.
     * It helps determine if the points are clockwise, counter-clockwise, or collinear.
     *
     * @param p1 The first point.
     * @param p2 The second point.
     * @param p3 The third point.
     * @return The cross product value.
     */
    private double calculateCrossProduct(Point p1, Point p2, Point p3) {
        return (p2.getX() - p1.getX()) * (p3.getY() - p1.getY())
                - (p2.getY() - p1.getY()) * (p3.getX() - p1.getX());
    }

    /**
     * Checks if this line intersects with two other lines.
     *
     * @param other1 The first line to check.
     * @param other2 The second line to check.
     * @return true if this line intersects with both lines, false otherwise.
     */
    public boolean isIntersecting(Line other1, Line other2) {
        boolean intersectsWithFirst = isIntersecting(other1);
        boolean intersectsWithSecond = isIntersecting(other2);
        return intersectsWithFirst && intersectsWithSecond;
    }

    /**
     * Returns the intersection point if the lines intersect, null otherwise.
     *
     * @param other The other line to check for intersection.
     * @return The intersection point, or null if there is no intersection.
     */
    public Point intersectionWith(Line other) {
        if (this.equals(other)) {
            return null;
        }
        double x1 = this.start.getX();
        double y1 = this.start.getY();
        double x2 = this.end.getX();
        double y2 = this.end.getY();
        double x3 = other.start.getX();
        double y3 = other.start.getY();
        double x4 = other.end.getX();
        double y4 = other.end.getY();

        // Check determinant value
        double determinant = determinantValue(other);
        // These two lines are parallel or coincident
        if (Math.abs(determinant) < COMPARISON_THRESHOLD) {
            // if the lines are continues.
            if (this.end.equals(other.start)) {
                return this.end;
            }
            // if the lines are continues.
            if (this.start.equals(other.start)) {
                return this.start;
            }
            return null;
        }
        // calculate the interception point value.
        double pointX = ((x1 * y2 - y1 * x2) * (x3 - x4) - (x1 - x2) * (x3 * y4 - y3 * x4)) / determinant;
        double pointY = ((x1 * y2 - y1 * x2) * (y3 - y4) - (y1 - y2) * (x3 * y4 - y3 * x4)) / determinant;
        if (isPointOnLine(this, pointX, pointY) && isPointOnLine(other, pointX, pointY)) {
            if (Math.abs(pointX) < COMPARISON_THRESHOLD) {
                pointX = 0;
            }
            if (Math.abs(pointY) < COMPARISON_THRESHOLD) {
                pointY = 0;
            }
            return new Point(pointX, pointY);
        }
        return null;
    }

    /**
     * Checks if a given point is on a line withe using length.
     *
     * @param x    The x-coordinate of the point to check.
     * @param y    The y-coordinate of the point to check.
     * @param line The line segment to check against.
     * @return true if the point is on the line segment, false otherwise.
     */
    public boolean isPointOnLine(Line line, double x, double y) {
        Point point = new Point(x, y);
        double lineLength = line.length();
        double distance1 = line.start.distance(point);
        double distance2 = point.distance(line.end);
        return Math.abs(distance1 + distance2 - lineLength) < COMPARISON_THRESHOLD;
    }

    /**
     * Checks if two lines are equal.
     *
     * @param other The other line to compare.
     * @return true if the lines are equal, false otherwise.
     */
    public boolean equals(Line other) {
        return (this.start.equals(other.end) && this.end.equals(other.start))
                || (this.start.equals(other.start) && this.end.equals(other.end));
    }
    /**
     * Returns the closest intersection point between this line and the given rectangle
     * to the start point of this line. If the line does not intersect with the rectangle,
     * returns null.
     * @param rect the rectangle to check for intersection
     * @return the closest intersection point to the start of the line, or null if no intersection exists
     */
    public Point closestIntersectionToStartOfLine(Rectangle rect) {
        java.util.List<Point> intersections = rect.intersectionPoints(this);
        if (intersections.isEmpty()) {
            return null;
        }
        Point closestIntersection = intersections.get(0);
        double minDistance = closestIntersection.distance(this.start);
        for (Point intersection : intersections) {
            double distance = intersection.distance(this.start);
            if (distance < minDistance) {
                closestIntersection = intersection;
                minDistance = distance;
            }
        }
        return closestIntersection;
    }
    @Override
    public void timePassed() {
    }
    @Override
    public void drawOn(DrawSurface d) {
        d.setColor(Color.BLACK);
        d.drawLine((int) this.start().getX(), (int) this.start().getY(),
                (int) this.end().getX(), (int) this.end().getY());
    }

    /**
     * add new line to the game.
     * @param g the game.
     */
    public void addToGame(Game g) {
        g.addSprite(this);
    }
}
