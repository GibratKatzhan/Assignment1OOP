package models;

import java.util.ArrayList;

public class Shape {
    private ArrayList<Point> points = new ArrayList<>();

    public void addPoint(Point point) {
        points.add(point);
    }

    public double calculatePerimeter() {
        double perimeter = 0;
        for (int i = 0; i < points.size(); i++) {
            Point next = points.get((i + 1) % points.size());
            perimeter += points.get(i).distance(next);
        }
        return perimeter;
    }

    public double getAverageSide() {
        if (points.size() < 2) return 0;
        return calculatePerimeter() / points.size();
    }

    public double getLongestSide() {
        double longest = 0;
        for (int i = 0; i < points.size(); i++) {
            Point next = points.get((i + 1) % points.size());
            longest = Math.max(longest, points.get(i).distance(next));
        }
        return longest;
    }
}