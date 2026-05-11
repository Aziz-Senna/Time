package util;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import main.Accueil;
import static util.Fenetre.fenetre;


/**
 * Dans cette classe, je crée une fenetre pour les options.
 * 
 * J'applique aussi le concept de Singleton 
 *      car je l'ai expliqué plutôt que j'essaie de faire en sorte d'avoir plusieurs fois la même fenetre.
 * Alors je crée une variable de classe de type de la classe puis sera retounée.
 * 
 * Cette classe ne fonctionne pas exactement comme 'FenetreChronometre' et 'FenetreMinuteur' car dans le menu, 
 * j'ai un bouton d'option et elle affichera une fenetre.
 * Les deux fonctionnalités ont déjà une classe pour les événements tandis que celle-ci non.
 * Et donc pour l'avoir je réutilise la fenetre et ses composants dans le constructeur.
 * C'est plus simple ainsi. 
 * @author Amine
 */
public class FenetreOptions extends Fenetre{
    
    private static FenetreOptions instance_fenetre_options = null;
    private FenetreOptions(){
        
        
        //Afficher la fenetre d'options
        this.miseEnFormeFenetre(600, 210, 250, 350);
        
        //Afficher les labels
        this.miseEnFormeLabel(new JLabel("Options"), 75, 10, 100, 30);
        this.miseEnFormeLabel(new JLabel("Couleur arrière plan :"), 10, 70, 120, 30);
        this.miseEnFormeLabel(new JLabel("Couleur labels : "), 10, 120, 100, 30);
        this.miseEnFormeLabel(new JLabel("Reinitialiser les couleurs :"), 10, 170, 150, 30);
        
        //Afficher les boutons
        this.miseEnFormeBouton(new JButton("ICI !"), 160, 75, 70, 20, true);
        this.miseEnFormeBouton(new JButton("ICI !"), 160, 125, 70, 20, true);
        this.miseEnFormeBouton(new JButton("ICI !"), 160, 175, 70, 20, true);
        this.miseEnFormeBouton(new JButton("Retourner"), 75, 250, 95, 35, true);
        
        //Mettre les couleurs de la fenetre par défaut
        themeCustom();
        
        //Premier bouton pour l'arrière plan
        liste_bouton.get(0).addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                //Demander la couleur
                Color nouvelle_couleur_fond = JColorChooser.showDialog(fenetre, "", Color.WHITE);
                fenetre.getContentPane().setBackground(nouvelle_couleur_fond);
                setCouleurFond(nouvelle_couleur_fond);
            }
        });
        
        //Deuxième bouton pour les labels
        liste_bouton.get(1).addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                //Demander la couleur
                Color nouvelle_couleur_label = JColorChooser.showDialog(fenetre, "", Color.BLACK);
                for(JLabel label : liste_labels){
                    label.setForeground(nouvelle_couleur_label);
                }
                setCouleurLabels(nouvelle_couleur_label);                
            }
        });
        
        //Bouton Reset
        liste_bouton.get(2).addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                themeDefaut();
            }
        });
        
        //Bouton Retourner
        liste_bouton.get(3).addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                themeCustom();
                effacerFenetre();
                Accueil.getInstance();
            }
        });
    }
    
    /**
     * C'est cette méthode qui permet de vérifier si la variable de classe est null. 
     * Si c'est le cas alors je retourne une instance de la classe, sinon on retourne l'instance déjà existante.
     * @return = instance_fenetre_option/ l'instance déjà existante.
     */
    public static FenetreOptions getInstance(){
        if(instance_fenetre_options == null) return new FenetreOptions();
        return instance_fenetre_options;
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
            label.setBackground(getCouleurLabels());
        }
        for(JButton bouton : liste_bouton){
            bouton.setBackground(Color.LIGHT_GRAY);
        }
        fenetre.repaint();
    }
    
    @Override
    public void themeDefaut(){
        this.setCouleurFond(Color.WHITE);
        this.setCouleurLabels(Color.BLACK);
        fenetre.getContentPane().setBackground(getCouleurFond());
        for(JLabel label : liste_labels){
            label.setForeground(getCouleurLabels());
        }
        for(JButton bouton : liste_bouton){
            bouton.setBackground(Color.LIGHT_GRAY);
        }
        fenetre.repaint();
    }

    
    /**
     * Ces méthodes ne servent à rien dans cette classe.
     * C'est juste pour appliquer correctement la généralistaion vers la classe Fenetre. 
     * Elle doit appeler toutes les méthodes présentes dans la super classe.
     */
    @Override
    public void mettreCouleurFond(Color color) {this.setCouleurFond(color);}    
    @Override
    public void mettreCouleurLabels(Color color){this.setCouleurLabels(color); }
    @Override
    public void miseEnFormeTextField(JTextField text_field, int x, int y, int height, int width) {}
    
}
