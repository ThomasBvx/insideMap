package front;

import java.awt.*;


import javax.swing.*;
import back.*;

public class Fenetre extends JFrame {
    
    private Container contentPane;
    private Grille grille;
    private DisplayGrille displayGrille;
    private CaseColorSelection caseColorSelection;
    private JPanel centerPanel;

    public Fenetre(Grille grille) {
        this.grille = grille;
        this.displayGrille = new DisplayGrille(grille, this);
        this.caseColorSelection = new CaseColorSelection(this);
        this.contentPane = this.getContentPane();
        this.contentPane.setLayout(new BorderLayout());
    }
    
    public void startApp(){
        this.setTitle("InsideMap");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1200, 1000);
        this.setVisible(true);
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.add(this.displayGrille);
        this.centerPanel = centerPanel;
        this.addPanel(this.centerPanel, BorderLayout.CENTER);

        JPanel eastPanel = new JPanel(new GridBagLayout()); 
        eastPanel.add(this.caseColorSelection);
        this.addPanel(eastPanel, BorderLayout.EAST);
    }

    public void addPanel(JPanel panel, String position) {
        this.contentPane.add(panel, position);
        this.revalidate();
        this.repaint();
    }

    public Grille getGrille() {
        return this.grille;
    }

    public void setGrille(Grille grille) {
        this.grille = grille;
    }

    public DisplayGrille getDisplayGrille() {
        return this.displayGrille;
    }

    public void setDisplayGrille(DisplayGrille newDisplayGrille) {
        this.contentPane.remove(this.centerPanel);
        this.displayGrille = newDisplayGrille;
        JPanel newCenterPanel = new JPanel(new GridBagLayout());
        newCenterPanel.add(this.displayGrille);
        this.centerPanel = newCenterPanel;
        this.addPanel(this.centerPanel, BorderLayout.CENTER);
        
    }

    public CaseColorSelection getCaseColorSelection() {
        return this.caseColorSelection;
    }
}
