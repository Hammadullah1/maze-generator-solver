package com.maze.algorithm;
import java.util.*;
public class BFSAlgorithm {
    private int[][] maze;
    private int rows;
    private int cols;
    private Queue<Point> queue;
    private boolean[][] visited;

    public BFSAlgorithm(int[][] maze) {
        this.maze = maze;
        this.rows = maze.length;
        this.cols = maze[0].length;
        this.queue = new LinkedList<>();
        this.visited = new boolean[rows][cols];
    }

    public List<Point> findPath(Point start, Point end) {
        queue.add(start);
        visited[start.getX()][start.getY()] = true;
        Point current = start;
        while (!queue.isEmpty()) {
            current = queue.poll();
            if (current.equals(end)) {
                return reconstructPath(start, end, current);
            }
            int[][] directions = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
            for (int[] dir : directions) {
                int newX = current.getX() + dir[0];
                int newY = current.getY() + dir[1];
                if (isValid(newX, newY) && !visited[newX][newY] && maze[newX][newY] == 0) {
                    visited[newX][newY] = true;
                    queue.add(new Point(newX, newY));
                }
            }
        }
        return new ArrayList<>();
    }

    private boolean isValid(int x, int y) {
        return x >= 0 && x < rows && y >= 0 && y < cols;
    }

    private List<Point> reconstructPath(Point start, Point end, Point current) {
        List<Point> path = new ArrayList<>();
        path.add(current);
        return path;
    }
}

class Point {
    private int x;
    private int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Point) {
            Point p = (Point) obj;
            return this.x == p.x && this.y == p.y;
        }
        return false;
    }

    public String toString() {
        return "(" + x + "," + y + ")";
    }
}