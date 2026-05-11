package util;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import static util.Fenetre.fenetre;
import static util.Fenetre.liste_labels;


/**
 * Cette classe sert à créer une fenetre pour la page d'accueil puisqu'elle sera réutilisée dans la class 'Accueil'.
 * @author Amine
 */
public class FenetreMenu extends Fenetre{

    @Override
    public void miseEnFormeFenetre(int x, int y, int height, int width) {
        fenetre.setBounds(x, y, height, width);
        fenetre.setResizable(false);
        fenetre.setLayout(null);
        fenetre.setVisible(true);
        fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fenetre.getContentPane().setBackground(this.getCouleurFond());
    }

    @Override
    public void miseEnFormeBouton(JButton bouton, int x, int y, int height, int width, boolean enable) {
        bouton.setFocusable(false);
        fenetre.add(bouton);
        bouton.setBounds(x, y, height, width);
        bouton.setEnabled(enable);
        liste_bouton.add(bouton);
    }

    @Override
    public void miseEnFormeLabel(JLabel label, int x, int y, int height, int width) {
        fenetre.add(label);
        label.setBounds(x, y, height, width);
        label.setForeground(this.getCouleurLabels());
        if(liste_labels.isEmpty() == true) label.setFont(new Font("Dialog", Font.BOLD, 25)); 
        else label.setFont(new Font("Serif", Font.BOLD, 12));
        liste_labels.add(label);  
    }

    @Override
    public void effacerFenetre() {
        //Boucle pour supprimer les boutons, labels, et textfield.
        for(JButton bouton : liste_bouton){
            fenetre.remove(bouton);
        }
        for(JLabel label : liste_labels){
            fenetre.remove(label);
        }
        
        liste_bouton.clear();
        liste_labels.clear();
        fenetre.repaint();
    }
    
    @Override
    public void themeCustom(){
        fenetre.setBackground(this.getCouleurFond());
        for(JLabel label : liste_labels){
            label.setForeground(getCouleurLabels());
        }
        for(JButton bouton : liste_bouton){
            bouton.setBackground(Color.WHITE);
        }
        fenetre.repaint();
    }
    
    /**
     * Ces méthodes ne servent à rien dans cette classe.<br>
     * C'est juste pour appliquer correctement la généralistaion vers la classe Fenetre.<br> 
     * Elle doit appeler toutes les méthodes présentes dans la super classe.
     */
    @Override
    public void miseEnFormeTextField(JTextField text_field, int x, int y, int height, int width) {}
    @Override
    public void mettreCouleurFond(Color color) {}
    @Override
    public void mettreCouleurLabels(Color color) {}
    @Override
    public void themeDefaut(){ }
    
}
