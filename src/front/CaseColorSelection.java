package front;

import java.awt.*;
import javax.swing.*;
import java.util.List;
import back.Case;
import back.Grille;

public class CaseColorSelection extends JPanel{

    private Fenetre mainFenetre;
    private JSlider ecartEntrePointsSlider;
    private JSlider margeSlider;
    private JSlider diametrePointSlider;
    private JSlider epaisseurLigneSlider;
    private JTextField textFieldForCase;
    private Color lastSelectedColor;
    
    public CaseColorSelection(Fenetre mainFenetre){
        this.mainFenetre = mainFenetre;
        this.setBackground(Color.white);
        this.setPreferredSize(new Dimension(200, 650));
        this.gridSizeSelectorInit();
        this.sliderEcartEntrePointsInit();
        this.sliderMargeInit();
        this.sliderDiametrePointInit();
        this.epaisseurLigneSliderInit();
        this.buttonsInit();
        this.deleteCaseButtonInit();
        this.textFieldInit();
    }

    public JSlider getEcartEntrePointsSlider() {
        return this.ecartEntrePointsSlider;
    }

    public JSlider getMargeSlider() {
        return this.margeSlider;
    }

    public JSlider getDiametrePointSlider() {
        return this.diametrePointSlider;
    }
    
    public JSlider getEpaisseurLigneSlider() {
        return this.epaisseurLigneSlider;
    }

    public JTextField getTextFieldForCase() {
        return this.textFieldForCase;
    }

    public Color getLastSelectedColor() {
        return this.lastSelectedColor;
    }
    
    private void gridSizeSelectorInit() {
        this.add(new JLabel("Taille de la grille"));
        JSpinner gridSizeSpinner = new JSpinner(new SpinnerNumberModel(9, 1, 100, 1));
        gridSizeSpinner.setPreferredSize(new Dimension(150, 30));
        gridSizeSpinner.addChangeListener(e -> {
            int newSize = (int) gridSizeSpinner.getValue();
            Grille newGrille = new Grille(newSize, newSize);
            DisplayGrille newDisplayGrille = new DisplayGrille(newGrille, this.mainFenetre);
            this.mainFenetre.setGrille(newGrille);
            this.mainFenetre.setDisplayGrille(newDisplayGrille);
        });
        this.add(gridSizeSpinner);
    }
    
    private void sliderEcartEntrePointsInit() {
        this.add(new JLabel("Ecart entre les points"));
        JSlider ecartEntrePointsSlider = new JSlider(20, 200, 100);
        ecartEntrePointsSlider.setPreferredSize(new Dimension(150, 50));
        ecartEntrePointsSlider.addChangeListener(e -> {
            int newEcart = ecartEntrePointsSlider.getValue();
            this.mainFenetre.getDisplayGrille().setEcartEntreDeuxPoints(newEcart);
            this.mainFenetre.getDisplayGrille().updatePreferredSize();
            this.mainFenetre.getDisplayGrille().repaint();
        });
        this.add(ecartEntrePointsSlider);
        this.ecartEntrePointsSlider = ecartEntrePointsSlider;
    }

    private void sliderMargeInit() {
        this.add(new JLabel("Marge de la grille"));
        JSlider margeSlider = new JSlider(0, 100, 10);
        margeSlider.setPreferredSize(new Dimension(150, 50));
        margeSlider.addChangeListener(e -> {
            int newMarge = margeSlider.getValue();
            this.mainFenetre.getDisplayGrille().setMarge(newMarge);
            this.mainFenetre.getDisplayGrille().updatePreferredSize();
            this.mainFenetre.getDisplayGrille().repaint();
        });
        this.add(margeSlider);
        this.margeSlider = margeSlider;
    }

    private void sliderDiametrePointInit() {
        this.add(new JLabel("Diamètre des points"));
        JSlider diametrePointSlider = new JSlider(5, 50, 30);
        diametrePointSlider.setPreferredSize(new Dimension(150, 50));
        diametrePointSlider.addChangeListener(e -> {
            int newDiametre = diametrePointSlider.getValue();
            this.mainFenetre.getDisplayGrille().setDiametrePoint(newDiametre);
            this.getMargeSlider().setValue(this.getMargeSlider().getValue() + 1);            
            this.getMargeSlider().setValue(this.getMargeSlider().getValue() - 1);
            this.mainFenetre.getDisplayGrille().updatePreferredSize();
            this.mainFenetre.getDisplayGrille().repaint();
        });
        this.add(diametrePointSlider);
        this.diametrePointSlider = diametrePointSlider;
    }

    private void epaisseurLigneSliderInit() {
        this.add(new JLabel("Epaisseur des lignes"));
        JSlider epaisseurLigneSlider = new JSlider(1, 20, 7);
        epaisseurLigneSlider.setPreferredSize(new Dimension(150, 50));
        epaisseurLigneSlider.addChangeListener(e -> {
            int newThickness = epaisseurLigneSlider.getValue();
            this.mainFenetre.getDisplayGrille().setEpaisseurLigne(newThickness);
            this.mainFenetre.getDisplayGrille().repaint();
        });
        this.add(epaisseurLigneSlider);
        this.epaisseurLigneSlider = epaisseurLigneSlider;
    }

    private void deleteCaseButtonInit() {
        JButton deleteCaseButton = new JButton("Effacer case");
        deleteCaseButton.setPreferredSize(new Dimension(150, 30));
        deleteCaseButton.addActionListener(e -> {
            Case selectedCase = this.mainFenetre.getDisplayGrille().getSelectedCase();
            if (selectedCase != null) {
                this.mainFenetre.getGrille().removeCase(selectedCase);
                this.mainFenetre.getDisplayGrille().repaint();
                this.mainFenetre.getDisplayGrille().setSelectedCase(null);
                this.textFieldForCase.setText("");
            }
        });
        this.add(deleteCaseButton);
    }
    
        private void buttonsInit() {
            List<Color> colors = List.of(Color.red, Color.green, Color.blue, Color.yellow, Color.orange, Color.cyan, Color.magenta, Color.gray, Color.black);
            for (Color color : colors) {
                JButton colorButton = new JButton();
                colorButton.setBackground(color);
                colorButton.setOpaque(true);
                colorButton.setBorderPainted(true);
                colorButton.setPreferredSize(new Dimension(50, 50));
                colorButton.addActionListener(e -> {
                    this.lastSelectedColor = color;
                    Case selectedCase = this.mainFenetre.getDisplayGrille().getSelectedCase();
                    if (selectedCase != null) {
                        selectedCase.setCouleur(color);
                        this.mainFenetre.getDisplayGrille().repaint();
                    }
                });
                this.add(colorButton);
            }
        }

    private void textFieldInit() {
        this.add(new JLabel("Texte de la case"));
        JTextField textField = new JTextField();
        textField.setPreferredSize(new Dimension(150, 30));
        textField.addCaretListener(e -> {
            Case selectedCase = this.mainFenetre.getDisplayGrille().getSelectedCase();
            if (selectedCase != null) {
                selectedCase.setTexte(textField.getText());
                this.mainFenetre.getDisplayGrille().repaint();
            }
        });
        this.add(textField);
        this.textFieldForCase = textField;
    }

    
}
