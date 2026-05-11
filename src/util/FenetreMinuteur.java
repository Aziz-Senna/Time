package util;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;


/**
 * Dans cette classe, je crée une fenetre pour le minuteur, elle sera réutilisé dans la classe 'Minuteur'.<br>
 * J'applique aussi le concept de Singleton 
 *      car je l'ai expliqué plutôt que j'essaie de faire en sorte d'avoir plusieurs fois la même fenetre.<br>
 * Alors je crée une variable de classe de type de la classe puis sera retounée.
 * @author Amine
 */

public class FenetreMinuteur extends Fenetre {
    
    private static FenetreMinuteur instance_fenetreMinuteur = null;
    private FenetreMinuteur(){   }
    
    
    
    /**
     * C'est cette méthode qui permet de vérifier si la variable de classe est null.<br> 
     * Si c'est le cas alors je retourne une instance de la classe, sinon on retourne l'instance déjà existante.
     * @return = instance_fenetreMinuteur/ l'instance déjà existante.
     */
    public static FenetreMinuteur getInstance(){
        if(instance_fenetreMinuteur == null) return new FenetreMinuteur();
        return instance_fenetreMinuteur;
    }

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
        fenetre.setFocusable(false);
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
        if(liste_labels.isEmpty() == true) label.setFont(new Font("Dialog", Font.BOLD, 12)); 
        else label.setFont(new Font("Serif", Font.BOLD, 17));
        liste_labels.add(label);  
    }

    @Override
    public void miseEnFormeTextField(JTextField text_field, int x, int y, int height, int width) {
        fenetre.add(text_field);
        text_field.setBounds(x, y, height, width);
        text_field.setFont(new Font("Serif", Font.BOLD, 20));
        liste_TextField.add(text_field);
    }
    
    @Override
    public void effacerFenetre(){
        
        //Boucle pour supprimer les boutons, labels, et textfield.
        for(JButton bouton : liste_bouton){
            fenetre.remove(bouton);
        }
        for(JLabel label : liste_labels){
            fenetre.remove(label);
        }
        for(JTextField text_field : liste_TextField){
            fenetre.remove(text_field);
        } 
        
        liste_bouton.clear();
        liste_labels.clear();
        liste_TextField.clear();
        fenetre.repaint();      //Forcer la fenetre à réafficher sans les composants.
    }
    
    @Override
    public void themeCustom(){
        fenetre.setBackground(this.getCouleurFond());
        for(JLabel label : liste_labels){
            label.setForeground(getCouleurLabels());
        }
        for(JButton bouton : liste_bouton){
            bouton.setBackground(Color.LIGHT_GRAY);
        }
        fenetre.repaint();
    }
    
    
    /**
     * Ces méthodes ne servent à rien dans cette classe.<br>
     * C'est juste pour appliquer correctement la généralistaion vers la classe Fenetre. <br>
     * Elle doit appeler toutes les méthodes présentes dans la super classe.
     */
    @Override
    public void themeDefaut(){}
    @Override
    public void mettreCouleurFond(Color color) {}
    @Override
    public void mettreCouleurLabels(Color color) {}
}
