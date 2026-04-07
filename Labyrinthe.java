import java.awt.Point;

public class Labyrinthe {
    private char[][] grille;
    private int rows, cols;
    private Point start, end;

    public Labyrinthe(char[][] grille) {
        this.grille = grille;
        this.rows = grille.length;
        this.cols = grille[0].length;
        trouverSE();
    }

    private void trouverSE() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grille[i][j] == 'S') start = new Point(i, j);
                if (grille[i][j] == 'E') end = new Point(i, j);
            }
        }
    }

    public boolean estValide(int x, int y) {
        return x >= 0 && y >= 0 && x < rows && y < cols && grille[x][y] != '#';
    }

    public void marquer(Point p) {
        if (grille[p.x][p.y] != 'S' && grille[p.x][p.y] != 'E') {
            grille[p.x][p.y] = '+';
        }
    }

    public void afficher() {
        for (char[] ligne : grille) {
            System.out.println(new String(ligne));
        }
    }

    public Point getStart() { return start; }
    public Point getEnd() { return end; }
    public int getRows() { return rows; }
    public int getCols() { return cols; }
}