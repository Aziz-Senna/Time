package util;

import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JButton;
import java.util.List;
import java.util.ArrayList;
import javax.swing.JLabel;
import javax.swing.JTextField;

/**
 * Cette classe contient le corps des méthodes lorsqu'une classe l'héritera.
 * 
 * Tous ses attributs seront réutilisés ici, ce qui optimise la gestion des objets au lieu d'en recréer inutilemenet.<br>
 * Par exemple créer plusieurs fenetres pour chaque programme, créer une liste différentes de chaque composants graphiques.<br>
 * C'est pour cela que ces attributs sont static.
 * 
 * @author Amine
 */
public abstract class Fenetre {
    public static JFrame fenetre = new JFrame();
    public static List<JButton> liste_bouton = new ArrayList<>();
    public static List<JLabel> liste_labels = new ArrayList<>();
    public static List<JTextField> liste_TextField = new ArrayList<>();    
    private static Color couleurFond = Color.WHITE, couleurLabels = Color.BLACK;
    
    /**
     * Cette méthode permet de mettre en forme visuellement la fenetre.<br> 
     * Mais en réalité il y a bien plus que cela, elle donne aussi ses caractéristiques tels que :<br>
     *      ->Dire si la fenetre peut etre réduite avec le bouton windows carré en haut à droite jutse avant le close.<br>
     *      ->Attribuer un layout = donner un gestionner de placement des composants graphiques, 
     *          il est toujours null car je place toujours moi-même mes composants.<br>
     *      ->Dire s'il est visible.<br>
     *      ->Dire que lorsque je clique sur le close de windows en haut à droite, le programme s'arrete.<br>
     *      ->Attribuer une couleur de fond.<br>
     * @param x position sur l'axe des abscisses
     * @param y position sur l'axe des ordonnées
     * @param height la hauteur de la fenetre
     * @param width la largeur de la fenetre.
     */
    public abstract void miseEnFormeFenetre(int x, int y, int height, int width);
    
    /**
     * Cette méthode modifie la couleur de fond de chaque fonctionnalité.<br>
     * Donc si je la change je la retrouve sur toutes les fenetres (Menu, Options, Minuteur, Chronomètre).<br>
     * Elle impacte avec elle la variable static couleurFond.
     * @param color le paramère de la couleur qui permet de changer la couleur. 
     * 
     */    
    public abstract void mettreCouleurFond(Color color);
    
    
    
    /**
     * Cette méthode modifie la couleur des labels de manière général.
     * @param color la couleur à attribuer. 
     */
    public abstract void mettreCouleurLabels(Color color);
    
    
    
    /**
     * Elle met la couleur de fond en blanc et les labels en noir.
     */
    public abstract void themeDefaut();
    
    
    
    /**
     * Elle récupère la valeur des variables couleurFond et couleurLabels. <br>
     * En fonction des couleurs choisies par l'utilisateur. <br>
     * Puis met la couleur de fond et la couleur des labels par ceux de l'utilisateur.<br>
     */
    public abstract void themeCustom();
    
    
    /**
     * Cette méthode permet de mettre en forme visuellement le bouton.<br> 
     * Mais en réalité il y a bien plus que cela, elle donne aussi ses caractéristiques tels que :<br>
     *      ->Le rendre focus.<br>
     *      ->Dire s'il est disponible.<br>
     *      ->Le placer dans la fenetre<br>
     *      ->Ajouter le bouton dans la liste liste_bouton.<br>
     * @param bouton le bouton à ajouter et mettre en forme.
     * @param x position sur l'axe des abscisses.
     * @param y position sur l'axe des ordonnées.
     * @param height la hauteur du bouton.
     * @param width la largeur du bouton.
     * @param enable si le bouton peut etre disponible/cliquable.
     */
    public abstract void miseEnFormeBouton(JButton bouton, int x, int y, int height, int width, boolean enable);
    
    
    
    /**
     * Cette méthode permet de mettre en forme visuellement le label.<br> 
     * Mais en réalité il y a bien plus que cela, elle donne aussi ses caractéristiques tels que :<br>
     *      ->Attribuer une couleur de police.<br>
     *      ->Le placer dans la fenetre<br>
     *      ->Ajouter le label dans la liste liste_labels.
     * @param label le label à ajouter et à placer.
     * @param x position sur l'axe des abscisses.
     * @param y position sur l'axe des ordonnées.
     * @param height la hauteur du label.
     * @param width la largeur du label.
     */
    public abstract void miseEnFormeLabel(JLabel label, int x, int y, int height, int width);
    
    /**
     * Un JTextField est un champ de texte, de base c'est une zone dédiée pour que l'utilisateur entre des données 
     * mais uniquement avant le démarrage du minuteur. <br>
     * Après le démarrage, on ne peut plus insérer de données.<br>
     * <p>
     * Cette méthode permet de mettre en forme visuellement le champ de texte.<br> 
     * Mais en réalité il y a bien plus que cela, elle donne aussi ses caractéristiques tels que :<br>
     *      ->Attribuer une couleur de police.<br>
     *      ->Le placer dans la fenetre<br>
     *      ->Ajouter le champ de texte dans la liste liste_TextField.
     * @param text_field le champ de texte à ajouter et à placer.
     * @param x position sur l'axe des abscisses.
     * @param y position sur l'axe des ordonnées.
     * @param height la hauteur du champ de texte.
     * @param width la largeur du champ de texte.
     */
    public abstract void miseEnFormeTextField(JTextField text_field, int x, int y, int height, int width);
    
    
    
    /**
     * Elle permet de mettre à fenetre 'vide'. <br>
     * Car en réalité elle n'est pas vide mais juste elle supprime les éléments que le programme a ajouté au fur-et-à-mesure.<br>
     * Car si j'utilise la méthode removeAll(), j'aurai un écran noir. <br>
     * Et elle vide également le contenu des listes : liste_bouton, liste_labels et liste_TextField.<br>
     * Puis dit aussi de repaindre la fenetre, c'est-à-dire forcer l'actualisation du contenu de la fenetre.
     */
    public abstract void effacerFenetre();
    
    public Color getCouleurFond(){ return couleurFond;}
    public Color getCouleurLabels(){ return couleurLabels;}
    public void setCouleurFond(Color color){ couleurFond = color;}
    public void setCouleurLabels(Color color){ couleurLabels = color;}
    
}
