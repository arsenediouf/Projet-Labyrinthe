public abstract class LabyrintheSolver {
    protected Labyrinthe labyrinthe;
    protected int casesExplorees;
    protected long tempsExecution;

    public LabyrintheSolver(Labyrinthe labyrinthe) {
        this.labyrinthe = labyrinthe;
        this.casesExplorees = 0;
    }

    public abstract boolean solve();

    public int getCasesExplorees() {
        return casesExplorees;
    }

    public long getTempsExecution() {
        return tempsExecution;
    }
}