import back.*;
import front.*;

public class Main {
    public static void main(String[] args) {
        int tailleX = 9;
        int tailleY = 9;
        Grille grille = new Grille(tailleX, tailleY);

        Fenetre fenetre = new Fenetre(grille);
        fenetre.startApp();
    }
}