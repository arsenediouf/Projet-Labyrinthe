public class Comparateur {

    public static void comparer(Labyrinthe lab) {

        System.out.println("=== DFS ===");
        DFSSolver dfs = new DFSSolver(lab);
        dfs.solve();
        lab.afficher();
        System.out.println("Cases explorées : " + dfs.getCasesExplorees());
        System.out.println("Temps : " + dfs.getTempsExecution());

        System.out.println("\n=== BFS ===");
        BFSSolver bfs = new BFSSolver(lab);
        bfs.solve();
        lab.afficher();
        System.out.println("Cases explorées : " + bfs.getCasesExplorees());
        System.out.println("Temps : " + bfs.getTempsExecution());

        if (dfs.getTempsExecution() < bfs.getTempsExecution()) {
            System.out.println("\nDFS est plus rapide");
        } else {
            System.out.println("\nBFS est plus rapide");
        }
    }
}