public class Main {
    public static void main(String[] args) {

        char[][] grille = {
                {'#','#','#','#','#','#','#'},
                {'#','S','=','=', '=', 'E','#'},
                {'#','=','#','#','#','=', '#'},
                {'#','=','#','#','#','=', '#'},
                {'#','#','#','#','#','#','#'}
        };

        Labyrinthe lab = new Labyrinthe(grille);

        Comparateur.comparer(lab);
    }
}