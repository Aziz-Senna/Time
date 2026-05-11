package minuteur;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.Timer;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import main.Accueil;
import static util.Fenetre.liste_TextField;
import util.FenetreMinuteur;
import static minuteur.Minuteur.clip;
import static minuteur.Minuteur.timer;
import util.Fenetre;

public class Minuteur extends Fenetre{
    
    public static Clip clip;
    public static Timer timer;
    private static boolean active = true;
    private static int heure = 0;
    private static int minute = 0;
    private static int seconde = 0;
    private static final File repertoire = new File("music");
    private static File[] listeFichiers = repertoire.listFiles();
    
    public Minuteur(){
        FenetreMinuteur fenetreMinuteur = FenetreMinuteur.getInstance();
        //Mise en forme de la fenetre avec toutes les caractéristiques.
        fenetreMinuteur.miseEnFormeFenetre(600, 210, 300, 450);
        
        //Ajout des 4 boutons par une composition qui seront enregistrées dans une liste.
        fenetreMinuteur.miseEnFormeBouton(new JButton("Démarrer"), 100, 240, 90, 35, false);
        fenetreMinuteur.miseEnFormeBouton(new JButton("Pause"), 60, 280, 75, 35, true);
        fenetreMinuteur.miseEnFormeBouton(new JButton("Stop"), 150, 280, 75, 35, true);
        fenetreMinuteur.miseEnFormeBouton(new JButton("Retourner"), 100, 320, 100, 35, true);
        
        //Ajout des 4 labels par une composition qui seront enregistrées dans une liste.
        fenetreMinuteur.miseEnFormeLabel(new JLabel("Liste des sonneries :"), 90, 100, 120, 40);
        fenetreMinuteur.miseEnFormeLabel(new JLabel("h"), 80, 55, 150, 20);
        fenetreMinuteur.miseEnFormeLabel(new JLabel("min"), 150, 50, 30, 30);
        fenetreMinuteur.miseEnFormeLabel(new JLabel("s"), 230, 50, 30, 30);
        
        //Ajout des 3 TextField par une composition qui seront enregistrées dans une liste.
        fenetreMinuteur.miseEnFormeTextField(new JTextField("0"), 50, 50, 30, 30);
        fenetreMinuteur.miseEnFormeTextField(new JTextField("0"), 120, 50, 30, 30);
        fenetreMinuteur.miseEnFormeTextField(new JTextField("0"), 200, 50, 30, 30);
        
        //Mettre le thème des couleurs par défaut
        fenetreMinuteur.themeCustom();
        
        //Ajout de la liste des différentes sonneries.
        JList listeMusic = new JList<>(listeFichiers); 
        listeMusic.addListSelectionListener(new ListSelectionListener() {		
            @Override
            public void valueChanged(ListSelectionEvent e) {
               JList list = (JList)e.getSource();
               liste_bouton.get(0).setEnabled(true);
            }
         });
        
        //Ajout de la barre de scroll en implémentant à l'intérieur la liste.
        JScrollPane bar = new JScrollPane(listeMusic);
        bar.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        bar.setViewportView(listeMusic);
        bar.setBounds(40, 140, 210, 60);
        fenetre.add(bar);
        
        //Bouton Démarrer, démarre le compte-à-rebours. 
        liste_bouton.get(0).addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                heure = Integer.parseInt(liste_TextField.get(0).getText());
                minute = Integer.parseInt(liste_TextField.get(1).getText()); 
                seconde = Integer.parseInt(liste_TextField.get(2).getText());
                timer = new Timer(1000, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {                    
                    décompte();
                    liste_TextField.get(0).setText(String.valueOf(heure));
                    liste_TextField.get(1).setText(String.valueOf(minute));
                    liste_TextField.get(2).setText(String.valueOf(seconde));
                    if(heure == 0 && minute == 0 && seconde == 0)
                    {
                        ((Timer) e.getSource()).stop();
                        playMusic((File) listeMusic.getSelectedValue());
                    }                    
                }
            });
            timer.start(); 
            listeMusic.setEnabled(false);
        }});
        
        //Bouton Pause, met en pause le compte-à-rebours.
        liste_bouton.get(1).addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {                
               if(active == true )
               {
                   active = false;
                   if (timer != null)
                        timer.stop();
               }
               else if(active == false)
               {
                   active = true;
                   timer.start();
                   décompte();
                }
            }               
        });
        
        /**
         * Bouton Stop, 
         * Le timer s'arrete et la musique choisie dans la liste est lancée. 
         * Le minuteur est réinitialisé.
         */
        
        liste_bouton.get(2).addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                if(clip != null)
                    clip.stop();                
                if (timer != null) {
                    timer.stop();
                    listeMusic.setEnabled(true);
                }
                liste_TextField.get(0).setText("0");
                liste_TextField.get(1).setText("0");
                liste_TextField.get(2).setText("0");
                heure = 0;
                minute = 0;
                seconde = 0;
            }
        });
        
        //Bouton Retourner, retourner à la page d'accueil.
        liste_bouton.get(3).addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fenetreMinuteur.effacerFenetre();                
                fenetre.remove(listeMusic);             //Suppression de la liste des sonneries                
                fenetre.remove(bar);                    //Suppresion de la barre de scroll  
                Accueil.getInstance();
            }
        });
    }
    
    /**
     * Cette méthode lance la musique que l'utilisateur a choisi. 
     * @param filepath : le chemin de la musique choisie.
     */
    private static void playMusic(File filepath) {
        try {            
            AudioInputStream audioInput = AudioSystem.getAudioInputStream(filepath);
            clip = AudioSystem.getClip(); 
            clip.open(audioInput);
            clip.start();
            clip.loop(Clip.LOOP_CONTINUOUSLY);            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }
    
    
    /**
     * Cette méthode sert à désincrémenter la valeur des heures, minutes et secondes.
     */ 
    private static void décompte(){
        if (heure > 0 || minute > 0 || seconde > 0){
            if (seconde > 0)
                seconde--; 
            else{
                seconde = 59;
                if (minute > 0)
                    minute --;
                else 
                {
                    minute = 59;
                    if (heure > 0)
                        heure--;
                }
            }
        }    
    }
    
    /*
     * Ces méthodes ne servent à rien dans cette classe.
     * C'est juste pour appliquer correctement la généralistaion vers la classe Fenetre. 
     * Elle doit appeler toutes les méthodes présentes dans la super classe.
     */
    @Override
    public void miseEnFormeFenetre(int x, int y, int height, int width) { }
    @Override
    public void miseEnFormeBouton(JButton bouton, int x, int y, int height, int width, boolean enable) {}
    @Override
    public void miseEnFormeLabel(JLabel label, int x, int y, int height, int width) {  }
    @Override
    public void miseEnFormeTextField(JTextField text_field, int x, int y, int height, int width) {}
    @Override
    public void effacerFenetre() { }
    @Override
    public void themeDefaut(){}
    @Override
    public void mettreCouleurFond(Color color) {}
    @Override
    public void mettreCouleurLabels(Color color) {}
    @Override
    public void themeCustom() {}
}
