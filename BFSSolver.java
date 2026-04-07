import java.awt.Point;
import java.util.*;

public class BFSSolver extends LabyrintheSolver {

    public BFSSolver(Labyrinthe labyrinthe) {
        super(labyrinthe);
    }

    @Override
    public boolean solve() {
        long startTime = System.nanoTime();

        Queue<Point> queue = new LinkedList<>();
        boolean[][] visited = new boolean[labyrinthe.getRows()][labyrinthe.getCols()];
        Map<Point, Point> parent = new HashMap<>();

        Point start = labyrinthe.getStart();
        Point end = labyrinthe.getEnd();

        queue.add(start);
        visited[start.x][start.y] = true;

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        while (!queue.isEmpty()) {
            Point current = queue.poll();
            casesExplorees++;

            if (current.equals(end)) {
                reconstruireChemin(parent, start, end);
                tempsExecution = System.nanoTime() - startTime;
                return true;
            }

            for (int i = 0; i < 4; i++) {
                int nx = current.x + dx[i];
                int ny = current.y + dy[i];

                if (labyrinthe.estValide(nx, ny) && !visited[nx][ny]) {
                    Point voisin = new Point(nx, ny);
                    queue.add(voisin);
                    visited[nx][ny] = true;
                    parent.put(voisin, current);
                }
            }
        }

        tempsExecution = System.nanoTime() - startTime;
        return false;
    }

    private void reconstruireChemin(Map<Point, Point> parent, Point start, Point end) {
        Point current = end;
        while (!current.equals(start)) {
            labyrinthe.marquer(current);
            current = parent.get(current);
        }
    }
}