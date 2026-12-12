package models;
import java.util.ArrayList;

public class Shape {
    // container of Points (e.g. ArrayList<Point>)
    private ArrayList<Point> points;
    public Shape() {
        points = new ArrayList<>();
    }
    // addPoint(Point) - adds to the container
    public void addPoint(Point point) {
        points.add(point);
    }

    // calculatePerimeter()
    public double calculatePerimeter() {
        double perimeter = 0;

        if (points.size() < 2) {
            return 0;
        }

        for (int i = 0; i < points.size(); i++) {
            int next = (i + 1) % points.size();

            perimeter += points.get(i).distance(points.get(next));
        }

        return perimeter;
    }
    // getAverageSide()
    public double getAverageSide() {
        if (points.size() < 2) {
            return 0;
        }

        return calculatePerimeter() / points.size();
    }
    // getLongestSide()
    public double getLongestSide() {
        double longest = 0;

        if (points.size() < 2) {
            return 0;
        }

        for (int i = 0; i < points.size(); i++) {
            int next = (i + 1) % points.size();

            double distance = points.get(i).distance(points.get(next));

            if (distance > longest) {
                longest = distance;
            }
        }

        return longest;
    }

}
