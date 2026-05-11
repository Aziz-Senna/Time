package main;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import static util.Fenetre.liste_bouton;
import util.FenetreMenu;
import util.FenetreOptions;



/**
 * Cette classe sera la classe principale, c'est à partir d'elle que le programme s'exécute. <br>
 * Elle reprend le concept de Singleton.<br> 
 * <p>
 * Et grâce à ses boutons, le programme nous redirigera vers les classes concernées :<br> 
 *      ->Minuteur qui utilisera FenetreMinuteur<br>
 *      ->Chronometre qui utilisera FenetreChronometre<br>
 *      ->FenetreOptions
 * @author Amine
 */
public class Accueil extends FenetreMenu{
    
    private static Accueil instance_Acceuil = null;
    
    private Accueil(){
        FenetreMenu fenetreMenu = new FenetreMenu();
        fenetreMenu.miseEnFormeFenetre(600, 210, 300, 450);
        
        //Ajout des labels par une composition enregistrées dans une liste.
        fenetreMenu.miseEnFormeLabel(new JLabel("TIME"), 115, 25, 100, 35);
        fenetreMenu.miseEnFormeLabel(new JLabel("@Aziz_Senna"), 105, 350, 100, 35);
        
        //Ajout des boutons par une composition enregistrées dans une liste
        fenetreMenu.miseEnFormeBouton(new JButton(), 50, 180, 60, 60, true);
        fenetreMenu.miseEnFormeBouton(new JButton(), 175, 180, 60, 60, true);
        fenetreMenu.miseEnFormeBouton(new JButton(), 250, 10, 30, 30, true);
        
        //Insertion des icones pour chaque bouton
        liste_bouton.get(0).setIcon(new ImageIcon("chronometre.jpg"));
        liste_bouton.get(1).setIcon(new ImageIcon("minuteur.jpg"));
        liste_bouton.get(2).setIcon(new ImageIcon("options.jpg")); 
        
        fenetreMenu.themeCustom();
        
        //Bouton Chronometre elle nous redirige vers la classe Chronometre.
        liste_bouton.get(0).addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fenetreMenu.effacerFenetre();
                new chronometre.Chronometre();
            }
        });
        
        //Bouton Minuteur elle nous redirige vers la classe Minuteur.
        liste_bouton.get(1).addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fenetreMenu.effacerFenetre();
                new minuteur.Minuteur();
            }
        });
        
        //Bouton Options, elle nous redirige vers la classe FenetreOptions.
        liste_bouton.get(2).addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fenetreMenu.effacerFenetre();
                FenetreOptions.getInstance();                            
            }
        });
    }
    
    /**
     * Retourne l'instance unique de la classe.
     * @return instance_Acceuil/l'instance de la classe.
     */
    public static Accueil getInstance(){
        if(instance_Acceuil == null) return new Accueil();
        return instance_Acceuil;
    }
    
    /**
     * Démarrage principale de l'application.
     * @param args 
     */
    public static void main(String[] args){
        Accueil.getInstance();
    }    
}
