package chronometre;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Calendar;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.Timer;
import main.Accueil;
import util.Fenetre;
import static util.Fenetre.liste_bouton;
import static util.Fenetre.liste_labels;
import util.FenetreChronometre;

public class Chronometre extends Fenetre{    
    
    private static Timer timer;
    private static boolean active = true;
    private static int heure = 0;
    private static int minute = 0;
    private static int seconde = 0;
    private static String enregistrement;
    
    public Chronometre(){
        FenetreChronometre fenetreChrono = FenetreChronometre.getInstance();
        fenetreChrono.miseEnFormeFenetre(600,210,300,450);
        
        //Ajout des 4 boutons par une composition dans une liste.
        fenetreChrono.miseEnFormeBouton(new JButton("Démarrer"), 100, 240, 100, 35, true);
        fenetreChrono.miseEnFormeBouton(new JButton("Pause"), 70, 280, 75, 35, false);
        fenetreChrono.miseEnFormeBouton(new JButton("Reset"), 150, 280, 75, 35, true);
        fenetreChrono.miseEnFormeBouton(new JButton("Retourner"), 100, 320, 100, 35, true);
        
        //Ajout des 5 labels par une composition qui seront enregistrées dans une liste.
        fenetreChrono.miseEnFormeLabel(new JLabel("0"), 90,50,50,40);
        fenetreChrono.miseEnFormeLabel(new JLabel(":"), 120,50,50,40);
        fenetreChrono.miseEnFormeLabel(new JLabel("0"), 145,50,50,40);
        fenetreChrono.miseEnFormeLabel(new JLabel(","), 170,50,50,60);
        fenetreChrono.miseEnFormeLabel(new JLabel("0"), 190,50,50,40);
        
        //Mettre le thème des couleurs par défaut
        fenetreChrono.themeCustom();
        
        //Bouton Démarrer, lance le compteur/timer.
        liste_bouton.get(0).addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) { 
                timer = new Timer(1000, new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {                        
                        lancerChrono();    
                        liste_labels.get(0).setText(String.valueOf(heure));
                        liste_labels.get(2).setText(String.valueOf(minute));
                        liste_labels.get(4).setText(String.valueOf(seconde));
                        }
                    });
                    timer.start();
                    boolean active = true;
                    liste_bouton.get(0).setEnabled(false);
                    liste_bouton.get(1).setEnabled(true);
                    liste_bouton.get(2).setEnabled(true);
              }
        });
        
        //Bouton Pause, met en pause le compteur/timer.
        liste_bouton.get(1).addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {                
               if(active == true )
               {
                   timer.stop();
                   active = false;  
               }
               else if(active == false)
               {
                   active = true;
                   timer.start();
                   lancerChrono();
                }
            }               
        });
        
        
        /*
         * Bouton Reset, elle arrete le compteur/timer et le réinistialise à 0h 0 min 0s.
         * Elle récupère le temps final et l'enregistre dans le fichier 'Records.txt' avec la raison de ce temps (obligatoire).
         * Elle récupère également la date et heure actuelle pour se repérer plus facilement. 
         * 
         * Les informations seront enregistrées dans cette ordre :
         *      ->Motif du temps établi.
         *      ->Date et heure de l'utilisation.
         *      ->Le temps enregistré.
        */
        liste_bouton.get(2).addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) { 
                if (timer != null)
                    timer.stop();
                Calendar calendar = Calendar.getInstance();
                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int day = calendar.get(Calendar.DAY_OF_MONTH);
                int hour = calendar.get(Calendar.HOUR_OF_DAY);
                int min = calendar.get(Calendar.MINUTE);
                String date = day+"/"+(month+1)+"/"+year;
                String horloge = hour+" : "+min;
                String motif = JOptionPane.showInputDialog("Motif de l'enregistrement ?");
                while (motif == null || motif.equals("")){
                    motif = JOptionPane.showInputDialog("Motif de l'enregistrement ?");
                }
                enregistrement = "Motif : " + motif + "\n" + 
                        "A la date du "+date+" à "+horloge+"."
                        + "\nTemps enregistré : "+heure +"(h) "+minute+"(min) "+seconde+"(sec)";
                
                
                try {  
                    PrintWriter writer = new PrintWriter("Records.txt");
                    writer.println(enregistrement+"\n\n"); 
                    writer.close();
                } catch (IOException e){
                    JOptionPane.showMessageDialog(null,"Erreur lors de l'écriture du fichier");
                }
                liste_labels.get(0).setText("0");
                liste_labels.get(2).setText("0");
                liste_labels.get(4).setText("0");
                active = false;
                liste_bouton.get(0).setEnabled(true);
                liste_bouton.get(0).setEnabled(false);
                heure = 0;
                minute = 0;
                seconde = 0;
         }               
        });
        
        //Bouton Retourner, retourner à la page d'accueil.
        liste_bouton.get(3).addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fenetreChrono.effacerFenetre();   
                Accueil.getInstance();
            }
        });
    }    
    
    /**
     * Cette méthode sert à incrémenter la valeur des heures, minutes et secondes.
     */    
    public static void lancerChrono(){        
        seconde++;
        if (seconde == 60) {
            seconde = 0;
            minute++;
            if (minute == 60) {
                minute = 0;
                heure++;
            }
        }
    }
    
    /**
     * Ces méthodes ne servent à rien dans cette classe.
     * C'est juste pour appliquer correctement la généralistaion vers la classe Fenetre. 
     * Elle doit appeler toutes les méthodes présentes dans la super classe.
     */    
    @Override
    public void miseEnFormeFenetre(int x, int y, int height, int width) {}
    @Override
    public void miseEnFormeBouton(JButton bouton, int x, int y, int height, int width, boolean enable) {}
    @Override
    public void miseEnFormeLabel(JLabel label, int x, int y, int height, int width) {}
    @Override
    public void miseEnFormeTextField(JTextField text_field, int x, int y, int height, int width) {}
    @Override
    public void effacerFenetre() {}
    @Override
    public void themeDefaut(){} 
    @Override
    public void mettreCouleurFond(Color color) {}
    @Override
    public void mettreCouleurLabels(Color color) {}
    @Override
    public void themeCustom() {}
}
