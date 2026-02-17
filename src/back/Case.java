package back;

import java.util.*;
import java.awt.Color;

public class Case {
    private HashMap<String, Point> coins;
    private Color couleur;
    private String texte = "";

    public Case(Point pointNO, Point pointNE, Point pointSO, Point pointSE) {
        this.coins = new HashMap<>();
        this.coins.put("NO", pointNO);
        this.coins.put("NE", pointNE);
        this.coins.put("SO", pointSO);
        this.coins.put("SE", pointSE);
    }

    public Point getPointNO() {
        return this.coins.get("NO");
    }

    public Point getPointNE() {
        return this.coins.get("NE");
    }

    public Point getPointSO() {
        return this.coins.get("SO");
    }

    public Point getPointSE() {
        return this.coins.get("SE");
    }

    public HashMap<String, Point> getPoints() {
        return this.coins;
    }

    public void setPointNO(Point pointNO) {
        this.coins.put("NO", pointNO);
    }

    public void setPointNE(Point pointNE) {
        this.coins.put("NE", pointNE);
    }

    public void setPointSO(Point pointSO) {
        this.coins.put("SO", pointSO);
    }

    public void setPointSE(Point pointSE) {
        this.coins.put("SE", pointSE);
    }

    public Color getCouleur() {
        return this.couleur;
    }

    public String getTexte() {
        return this.texte;
    }

    public void setCouleur(Color couleur) {
        this.couleur = couleur;
    }

    public void setTexte(String texte) {
        this.texte = texte;
    }

    public String toString() {
        return "Case(NO: " + this.coins.get("NO") + ", NE: " + this.coins.get("NE") + ", SO: " + this.coins.get("SO") +
               ", SE: " + this.coins.get("SE") + ", Couleur: " + this.couleur + ", Texte: " + this.texte + ")";
    }
}
