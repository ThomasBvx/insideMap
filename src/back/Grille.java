package back;
import java.util.*;

public class Grille {
    private int tailleX;
    private int tailleY;
    private List<Point> points;
    private List<Ligne> lignes;
    private List<Case> cases;

    public Grille(int tailleX, int tailleY) {
        this.tailleX = tailleX;
        this.tailleY = tailleY;
        this.points = new ArrayList<Point>();
        this.lignes = new ArrayList<Ligne>();
        this.cases = new ArrayList<Case>();

        for (int i = 0; i < tailleX; i++) {
            for (int j = 0; j < tailleY; j++) {
                this.points.add(new Point(i, j));
            }
        }
    }

    public List<Point> getPoints() {
        return this.points;
    }
    
    public Point getPoint(int x, int y){
        for (Point point : this.points) {
            if (point.getCoordX() == x && point.getCoordY() == y) {
                return point;
            }
        }
        throw new IllegalArgumentException("Point (" + x + ", " + y + ") not found in the grid.");
    }

    private boolean doesPointBelongToGrid(Point point) {
        return this.points.contains(point);
    }

    private Object doPointsBelongToGrid(List<Point> points) {
        for (Point point : points) {
            if (!doesPointBelongToGrid(point)) {
                return point;
            }
        }
        return true;
    }

    public List<Ligne> getLignes() {
        return this.lignes;
    }

    public List<Case> getCases() {
        return this.cases;
    }

    public int getTailleX() {
        return this.tailleX;
    }

    public int getTailleY() {
        return this.tailleY;
    }

    public void setTailleX(int tailleX) {
        this.tailleX = tailleX;
    }

    public void setTailleY(int tailleY) {
        this.tailleY = tailleY;
    }

    public void addPoint(Point point) {
        this.points.add(point);
    }

    public void addLigne(Ligne ligne) {
        Object result = doPointsBelongToGrid(List.of(ligne.getPointA(), ligne.getPointB()));
        if (result instanceof Point) {
            throw new IllegalArgumentException("Point " + result + " does not belong to the grid.");
        }
        this.lignes.add(ligne);
    }

    public boolean areLignesEgales(Ligne ligne1, Ligne ligne2) {
        if ((ligne1.getPointA().equals(ligne2.getPointA()) && ligne1.getPointB().equals(ligne2.getPointB())) ||
            (ligne1.getPointA().equals(ligne2.getPointB()) && ligne1.getPointB().equals(ligne2.getPointA()))) {
            return true;
        }
        return false;
    }

    public void removeLigne(Ligne ligne) {
        this.lignes.remove(ligne);
    }

    public void addCase(Case caseGrille) {
        Object result = doPointsBelongToGrid(caseGrille.getPoints().values().stream().toList());
        if (result instanceof Point) {
            throw new IllegalArgumentException("Point " + result + " does not belong to the grid.");
        }
        this.cases.add(caseGrille);
    }

    public boolean areCasesEgales(Case case1, Case case2) {
        for (String coin : case1.getPoints().keySet()) {
            if (!case1.getPoints().get(coin).equals(case2.getPoints().get(coin))) {
                return false;
            }
        }
        return true;
    }

    public void removeCase(Case caseGrille) {
        this.cases.remove(caseGrille);
    }

}
