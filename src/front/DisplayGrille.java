package front;

import java.awt.*;
import javax.swing.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.geom.Rectangle2D;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

import back.*;

public class DisplayGrille extends JPanel implements MouseListener, MouseMotionListener {
    private Grille grilleToDisplay;
    private int ecartEntreDeuxPoints = 100;
    private int margeDeLaGrille = 10;
    private int diametrePoint = 30;
    private int epaisseurLigne = 7;
    private int mouseXPosition;
    private int mouseYPosition;
    private back.Point startPoint = null;
    private back.Point endPoint = null;
    private Case selectedCase = null;
    private Fenetre mainFenetre;

    public DisplayGrille(Grille grilleToDisplay, Fenetre mainFenetre) {
        this.mainFenetre = mainFenetre;
        this.grilleToDisplay = grilleToDisplay;

        if(this.mainFenetre.getCaseColorSelection() != null){
            this.margeDeLaGrille = this.mainFenetre.getCaseColorSelection().getMargeSlider().getValue();
            this.ecartEntreDeuxPoints = this.mainFenetre.getCaseColorSelection().getEcartEntrePointsSlider().getValue();
            this.diametrePoint = this.mainFenetre.getCaseColorSelection().getDiametrePointSlider().getValue();
            this.epaisseurLigne = this.mainFenetre.getCaseColorSelection().getEpaisseurLigneSlider().getValue();
        }
        this.margeDeLaGrille += this.diametrePoint / 2;
        this.setBackground(Color.lightGray);

        this.setPreferredSize(new Dimension((grilleToDisplay.getTailleX() - 1) * this.ecartEntreDeuxPoints + this.margeDeLaGrille * 2,
                                            (grilleToDisplay.getTailleY() - 1) * this.ecartEntreDeuxPoints + this.margeDeLaGrille * 2));
        this.addMouseListener(this);
        this.addMouseMotionListener(this);
    }

    public Grille getGrilleToDisplay() {
        return this.grilleToDisplay;
    }

    public void setGrilleToDisplay(Grille grilleToDisplay) {
        this.grilleToDisplay = grilleToDisplay;
    }

    public int getEcartEntreDeuxPoints() {
        return this.ecartEntreDeuxPoints;
    }

    public void setEcartEntreDeuxPoints(int ecartEntreDeuxPoints) {
        this.ecartEntreDeuxPoints = ecartEntreDeuxPoints;
    }

    public void setMarge(int marge) {
        this.margeDeLaGrille = marge + this.diametrePoint / 2;
    }

    public int getMarge() {
        return this.margeDeLaGrille - this.diametrePoint / 2;
    }

    public int getDiametrePoint() {
        return this.diametrePoint;
    }

    public void setDiametrePoint(int diametrePoint) {
        this.diametrePoint = diametrePoint;
    }

    public void setEpaisseurLigne(int epaisseurLigne) {
        this.epaisseurLigne = epaisseurLigne;
    }

    public void updatePreferredSize() {
        this.setPreferredSize(new Dimension((grilleToDisplay.getTailleX() - 1) * this.ecartEntreDeuxPoints + this.margeDeLaGrille * 2,
                                            (grilleToDisplay.getTailleY() - 1) * this.ecartEntreDeuxPoints + this.margeDeLaGrille * 2));
        this.revalidate();
    }

    @Override
    protected void paintComponent(Graphics g) {
        g.setColor(Color.black);
        super.paintComponent(g);
        this.displayCases(g);
        this.displayLignes(g);
        this.displayPoints(g);
        this.displayLigneEnConstruction(g);
    }

    public void displayPoints(Graphics g) {
        for (back.Point point : this.grilleToDisplay.getPoints()) {
            int x = point.getCoordX() * this.ecartEntreDeuxPoints - diametrePoint / 2 + this.margeDeLaGrille;
            int y = point.getCoordY() * this.ecartEntreDeuxPoints - diametrePoint / 2 + this.margeDeLaGrille;
            g.fillOval(x, y, diametrePoint, diametrePoint);
        }
    }

    public void displayLignes(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setStroke(new BasicStroke(this.epaisseurLigne));
        for (Ligne ligne : this.grilleToDisplay.getLignes()) {
            int x1 = ligne.getPointA().getCoordX() * this.ecartEntreDeuxPoints + this.margeDeLaGrille;
            int y1 = ligne.getPointA().getCoordY() * this.ecartEntreDeuxPoints + this.margeDeLaGrille;
            int x2 = ligne.getPointB().getCoordX() * this.ecartEntreDeuxPoints + this.margeDeLaGrille;
            int y2 = ligne.getPointB().getCoordY() * this.ecartEntreDeuxPoints + this.margeDeLaGrille;
            g2d.drawLine(x1, y1, x2, y2);
        }
    }

    public void displayCases(Graphics g) {
        for (Case caseGrille : this.grilleToDisplay.getCases()) {
            int xNO = caseGrille.getPointNO().getCoordX() * this.ecartEntreDeuxPoints + this.margeDeLaGrille;
            int yNO = caseGrille.getPointNO().getCoordY() * this.ecartEntreDeuxPoints + this.margeDeLaGrille;
            int width = this.ecartEntreDeuxPoints;
            int height = this.ecartEntreDeuxPoints;
            g.setColor(caseGrille.getCouleur());
            g.fillRect(xNO, yNO, width, height);
            g.setColor(Color.black);
            this.displayTexteOfCase(g, caseGrille, g.getFont());
        }
    }
    
    public void displayTexteOfCase(Graphics g, Case caseGrille, Font font){
        int xNOCase = caseGrille.getPointNO().getCoordX() * this.ecartEntreDeuxPoints + this.margeDeLaGrille;
        int yNOCase = caseGrille.getPointNO().getCoordY() * this.ecartEntreDeuxPoints + this.margeDeLaGrille;
        int widthCase = this.ecartEntreDeuxPoints;
        int heightCase = this.ecartEntreDeuxPoints;
        int xMilieuCase = xNOCase + widthCase / 2;
        int yMilieuCase = yNOCase + heightCase / 2;
        String texte = caseGrille.getTexte();
        FontMetrics fontMetrics = g.getFontMetrics(font);
        Rectangle2D textBounds = fontMetrics.getStringBounds(texte, g).getBounds2D();
        int textWidth = (int) textBounds.getWidth();
        int textHeight = (int) textBounds.getHeight();
        int xStartText = xMilieuCase - textWidth / 2;
        int yStartText = yMilieuCase - textHeight / 2;
        
        // Si le texte est trop grand
        if(textWidth > widthCase){
            ArrayList<String> lignesDuTexte = new ArrayList<>();
            lignesDuTexte.add(texte);
            String lastLine = texte;

            // On tente de le separer en lignes moins larges que la case
            while(fontMetrics.stringWidth(lastLine) > widthCase && lastLine.contains(" ")) {
                int adequateSpaceIndex = findLastSpaceWithinWidth(lastLine, fontMetrics, widthCase);
                if(adequateSpaceIndex == -1){
                    break;
                }
                String lineToMove = lastLine.substring(adequateSpaceIndex + 1);
                lignesDuTexte.set(lignesDuTexte.size() - 1, lastLine.substring(0, adequateSpaceIndex));
                lignesDuTexte.add(lineToMove);
                lastLine = lignesDuTexte.get(lignesDuTexte.size() - 1);
            }
            int sumOfLinesHeight = 0;

            // On affiche les lignes
            for(int i = 0; i < lignesDuTexte.size(); i++) {
                String line = lignesDuTexte.get(i);
                textBounds = fontMetrics.getStringBounds(line, g).getBounds2D();
                textWidth = (int) textBounds.getWidth();
                xStartText = xMilieuCase - textWidth / 2;
                yStartText = yMilieuCase - (textHeight * lignesDuTexte.size() / 2) + (i * textHeight);
                g.drawString(line, xStartText, (int)(yStartText + fontMetrics.getAscent()));
                sumOfLinesHeight += textBounds.getHeight();
            }
            lastLine = lignesDuTexte.get(lignesDuTexte.size() - 1);

            // Si ça rentre pas on efface le dernier caractère ou la dernière ligne
            while(fontMetrics.stringWidth(lastLine) > widthCase || sumOfLinesHeight > heightCase){
                JTextField textFieldForCase = this.mainFenetre.getCaseColorSelection().getTextFieldForCase();
                String texteOfTextField = textFieldForCase.getText();
                textFieldForCase.setText(texteOfTextField.substring(0, texteOfTextField.length() - 1));
                int heightLastLine = (int) fontMetrics.getStringBounds(lastLine, g).getBounds2D().getHeight();
                if(!lastLine.isEmpty()){
                    lastLine = lastLine.substring(0, lastLine.length() - 1);
                }
                if(lastLine.isEmpty()){
                    lignesDuTexte.remove(lignesDuTexte.size() - 1);
                    if(!lignesDuTexte.isEmpty()){
                        lastLine = lignesDuTexte.get(lignesDuTexte.size() - 1);
                    }
                    sumOfLinesHeight -= heightLastLine;
                }
            }
        }

        // Si le texte est plus petit que la case
        else if(textWidth <= widthCase && textHeight <= heightCase) {
            g.drawString(caseGrille.getTexte(), xStartText, (int)(yStartText + fontMetrics.getAscent()));
        }
        
    }

    public int findLastSpaceWithinWidth(String text, FontMetrics fontMetrics, int width) {
        int lastSpaceIndex = text.lastIndexOf(" ");
        while (lastSpaceIndex != -1) {
            String substring = text.substring(0, lastSpaceIndex);
            if (fontMetrics.stringWidth(substring) <= width) {
                return lastSpaceIndex;
            }
            lastSpaceIndex = text.lastIndexOf(" ", lastSpaceIndex - 1);
        }
        return -1;
    }

    public void displayLigneEnConstruction(Graphics g) {
        if (this.startPoint != null) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setStroke(new BasicStroke(this.epaisseurLigne));
            int xPoint = this.startPoint.getCoordX() * this.ecartEntreDeuxPoints + this.margeDeLaGrille;
            int yPoint = this.startPoint.getCoordY() * this.ecartEntreDeuxPoints + this.margeDeLaGrille;
            g2d.setColor(Color.blue);
            back.Point closestPoint = findClosestPointToMousePosition();
            g2d.drawLine(xPoint, yPoint,closestPoint.getCoordX() * this.ecartEntreDeuxPoints + this.margeDeLaGrille,
                        closestPoint.getCoordY() * this.ecartEntreDeuxPoints + this.margeDeLaGrille);
        }
    }

    public back.Point findClosestPointToMousePosition() {
        back.Point closestPoint = null;
        double closestDistance = Double.MAX_VALUE;
        for (back.Point point : this.grilleToDisplay.getPoints()) {
            int xPoint = point.getCoordX() * this.ecartEntreDeuxPoints + this.margeDeLaGrille;
            int yPoint = point.getCoordY() * this.ecartEntreDeuxPoints + this.margeDeLaGrille;
            double distance = Math.sqrt(Math.pow(this.mouseXPosition - xPoint, 2) + Math.pow(this.mouseYPosition - yPoint, 2));
            if (distance < closestDistance) {
                closestDistance = distance;
                closestPoint = point;
            }
        }
        return closestPoint;
    }

    public boolean endLine(){
        boolean hasLineEnded = false;
        if (this.startPoint != null) {
            this.endPoint = this.findClosestPointToMousePosition();
            
            boolean ligneAlreadyExists = false;
            for (Ligne ligne : this.grilleToDisplay.getLignes()) {
                if (this.grilleToDisplay.areLignesEgales(ligne, new Ligne(this.startPoint, this.endPoint))) {
                    this.grilleToDisplay.removeLigne(ligne);
                    ligneAlreadyExists = true;
                    break;
                }
            }
            if (!ligneAlreadyExists) {
                this.grilleToDisplay.addLigne(new Ligne(this.startPoint, this.endPoint));
            }
            this.startPoint = null;
            this.endPoint = null;
            hasLineEnded = true;
        }
        return hasLineEnded;
    }

    public void startLine(MouseEvent e) {
        int x = e.getX();
        int y = e.getY();
        for (back.Point point : this.grilleToDisplay.getPoints()) {
            int xPoint = point.getCoordX() * this.ecartEntreDeuxPoints + this.margeDeLaGrille;
            int yPoint = point.getCoordY() * this.ecartEntreDeuxPoints + this.margeDeLaGrille;
    
            if (Math.abs(x - xPoint) <= this.diametrePoint / 2 && Math.abs(y - yPoint) <= this.diametrePoint / 2 && this.startPoint == null) {
                this.startPoint = point;
                this.setTextFieldOfSelectedCase("");
            }
    
        }
    }

    public void createCase(){
        if(this.startPoint == null && this.endPoint == null) {
            HashMap<String, List<Integer>> coins = getCoinsFromMousePosition();
            Case caseToAdd = new Case(coordDisplayToPointInGrille(coins.get("NO").get(0), coins.get("NO").get(1)),
                                      coordDisplayToPointInGrille(coins.get("NE").get(0), coins.get("NE").get(1)),
                                      coordDisplayToPointInGrille(coins.get("SO").get(0), coins.get("SO").get(1)),
                                      coordDisplayToPointInGrille(coins.get("SE").get(0), coins.get("SE").get(1)));
            boolean caseAlreadyExists = false;
            for (Case caseGrille : this.grilleToDisplay.getCases()) {
                if (this.grilleToDisplay.areCasesEgales(caseGrille, caseToAdd)) {
                    String texteOfCase = caseGrille.getTexte();
                    this.setTextFieldOfSelectedCase(texteOfCase);
                    this.selectedCase = caseGrille;
                    caseAlreadyExists = true;
                    break;
                }
            }
            if (!caseAlreadyExists) {
                caseToAdd.setCouleur(this.mainFenetre.getCaseColorSelection().getLastSelectedColor());
                this.setTextFieldOfSelectedCase("");
                this.grilleToDisplay.addCase(caseToAdd);
                this.selectedCase = caseToAdd;
            }
        }
    }
    
    public back.Point coordDisplayToPointInGrille(int x, int y) {
        int coordX = (x - this.margeDeLaGrille) / this.ecartEntreDeuxPoints;
        int coordY = (y - this.margeDeLaGrille) / this.ecartEntreDeuxPoints;
        for (back.Point point : this.grilleToDisplay.getPoints()) {
            if (point.getCoordX() == coordX && point.getCoordY() == coordY) {
                return point;
            }
        }
        throw new IllegalArgumentException("Point (" + coordX + ", " + coordY + ") not found in the grid.");
    }

    public HashMap<String, List<Integer>> getCoinsFromMousePosition() {
        HashMap<String, List<Integer>> coins = new HashMap<>();
        int x = this.mouseXPosition;
        int y = this.mouseYPosition;

        int xBordGauche = x - ((x - this.margeDeLaGrille) % (this.ecartEntreDeuxPoints));
        int xBordDroite = xBordGauche + this.ecartEntreDeuxPoints;
        int yBordHaut = y - ((y - this.margeDeLaGrille) % (this.ecartEntreDeuxPoints));
        int yBordBas = yBordHaut + this.ecartEntreDeuxPoints;

        coins.put("NO", List.of(xBordGauche, yBordHaut));
        coins.put("NE", List.of(xBordDroite, yBordHaut));
        coins.put("SO", List.of(xBordGauche, yBordBas));
        coins.put("SE", List.of(xBordDroite, yBordBas));

        return coins;
    }

    public void mouseClicked(MouseEvent e) {
        this.selectedCase = null;
        if (!endLine()) {
            startLine(e);
            createCase();
        }
        this.repaint();
    }

    public void mousePressed(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}

    public void mouseDragged(MouseEvent e) {}
    public void mouseMoved(MouseEvent e) {
        this.mouseXPosition = e.getX();
        this.mouseYPosition = e.getY();
        if (this.startPoint != null) {
            this.repaint();
        }
    }

    public Case getSelectedCase() {
        return this.selectedCase;
    }

    public void setSelectedCase(Case selectedCase) {
        this.selectedCase = selectedCase;
    }

    public void setTextFieldOfSelectedCase(String text) {
        this.mainFenetre.getCaseColorSelection().getTextFieldForCase().setText(text);
    }
}
