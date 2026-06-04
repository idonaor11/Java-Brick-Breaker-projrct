package geometry;

/**
 * The geometry.Rectangle class represents a rectangle defined by its upper-left corner,
 * width, and height. It is used for geometric calculations such as intersection
 * detection with lines.
 */
public class Rectangle {
    private final Point upperLeft;
    private final double width;
    private final double height;

    /**
     * Constructs a new geometry.Rectangle with the specified upper-left corner, width, and height.
     * @param upperLeft the upper-left point of the rectangle
     * @param width the width of the rectangle
     * @param height the height of the rectangle
     */
    public Rectangle(Point upperLeft, double width, double height) {
        this.upperLeft = upperLeft;
        this.width = width;
        this.height = height;
    }

    /**
     * Returns a list of intersection points between this rectangle and the given line.
     * The list may be empty if there are no intersections.
     * @param line the line to check for intersections with the rectangle
     * @return a list of intersection points, possibly empty
     */
    public java.util.List<Point> intersectionPoints(Line line) {
        java.util.List<Point> intersections = new java.util.ArrayList<>();
        double x = upperLeft.getX();
        double y = upperLeft.getY();
        Point upperRight = new Point(x + width, y);
        Point lowerRight = new Point(x + width, y + height);
        Point lowerLeft = new Point(x, y + height);
        Line top = new Line(upperLeft, upperRight);
        Line bottom = new Line(lowerLeft, lowerRight);
        Line left = new Line(upperLeft, lowerLeft);
        Line right = new Line(upperRight, lowerRight);
        Line[] lines = new Line[] {top, bottom, left, right};
        for (Line l : lines) {
            if (l.intersectionWith(line) != null) {
                intersections.add(l.intersectionWith(line));
            }
        }
        return intersections;
    }

    /**
     * Returns the width of the rectangle.
     * @return the width
     */
    public double getWidth() {
        return width;
    }
    /**
     * Returns the height of the rectangle.
     * @return the height
     */
    public double getHeight() {
        return height;
    }

    /**
     * Returns the upper-left point of the rectangle.
     * @return the upper-left corner
     */
    public Point getUpperLeft() {
        return upperLeft;
    }
}
