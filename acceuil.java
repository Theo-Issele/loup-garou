import java.awt.EventQueue;
import java.util.*;
import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class acceuil {

	private JFrame frame;
	private JTextField nbjoueur;
	private JTextField tempsjour;
	private Partie partie;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					acceuil window = new acceuil();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	//Create the application.
	
	public acceuil() {
		initialize();
	}
	//Initialize the contents of the frame.
	 
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		nbjoueur = new JTextField();
		nbjoueur.setBounds(191, 72, 86, 20);
		frame.getContentPane().add(nbjoueur);
		nbjoueur.setColumns(10);
		
		JLabel lblNewLabel = new JLabel("Nombre de joueur :");
		lblNewLabel.setBounds(58, 75, 109, 14);
		frame.getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Temps du jour (en seconde) :");
		lblNewLabel_1.setBounds(10, 103, 182, 14);
		frame.getContentPane().add(lblNewLabel_1);
		
		tempsjour = new JTextField();
		tempsjour.setBounds(191, 100, 86, 20);
		frame.getContentPane().add(tempsjour);
		tempsjour.setColumns(10);
		
		JButton lancerlejeu = new JButton("Lancer le jeu");
		lancerlejeu.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
                int Nbjoueur = Integer.parseInt(nbjoueur.getText());
                // Créer la partie avec les joueurs et les rôles
                partie = new Partie(Nbjoueur);

                // Montre le rôle à chaque joueur un par un
                for (Joueur joueur : partie.getJoueurs()) {
                    JOptionPane.showMessageDialog(null, joueur.getNom() + ", cliquez pour voir votre rôle.");
                    JOptionPane.showMessageDialog(null, "Votre rôle est : " + joueur.getRole());
                    JOptionPane.showMessageDialog(null, "Passe à ton pote");
                }
                {
            	    while (!partie.estFinie()) {
            	        
            	        jouerNuit();

            	        if (partie.estFinie()) break;

            	        jouerJour();
            	    }

            	    JOptionPane.showMessageDialog(null, "La partie est terminée !");
            	    JOptionPane.showMessageDialog(null, "Les " + partie.getVainqueur() + " ont gagné !");
            	}
            }
        });
		lancerlejeu.setBounds(115, 164, 128, 23);
		frame.getContentPane().add(lancerlejeu);
		
		JLabel lblNewLabel_2 = new JLabel("Jeu du Loup Garou");
		lblNewLabel_2.setBounds(161, 18, 116, 14);
		frame.getContentPane().add(lblNewLabel_2);
	}
	
	private void jouerNuit() {
	    Map<Joueur, Integer> votesLoups = new HashMap<>();
	    Joueur voyante = null;

	    for (Joueur joueur : partie.getJoueurs()) {
	        if (!joueur.estVivant()) continue;

	        JOptionPane.showMessageDialog(null, joueur.getNom() + ", c'est ton tour (Nuit).");

	        if (joueur.getRole() == Role.LOUP_GAROU) {
	            Joueur cible = demanderCible(joueur);
	            if (cible != null) {
	                votesLoups.put(cible, votesLoups.getOrDefault(cible, 0) + 1);
	            }
	        } else if (joueur.getRole() == Role.VOYANTE) {
	            voyante = joueur;
	            Joueur choisi = demanderCible(joueur);
	            if (choisi != null) {
	                JOptionPane.showMessageDialog(null, "La voyante voit : " + choisi.getRole());
	            }
	        } else {
	            JOptionPane.showMessageDialog(null, "Vote blanc enregistré.");
	        }
	    }

	    // Calcul des votes des loups
	    Joueur victime = null;
	    int maxVotes = 0;
	    for (Map.Entry<Joueur, Integer> entry : votesLoups.entrySet()) {
	        if (entry.getValue() > maxVotes) {
	            maxVotes = entry.getValue();
	            victime = entry.getKey();
	        }
	    }

	    if (victime != null) {
	        victime.tuer();
	        JOptionPane.showMessageDialog(null, victime.getNom() + " a été dévoré pendant la nuit !");
	        JOptionPane.showMessageDialog(null, "C'était un " + victime.getRole());
	    } else {
	        JOptionPane.showMessageDialog(null, "Personne n'a été éliminé cette nuit.");
	    }
	}
	private Joueur demanderCible(Joueur joueur) {
	    List<Joueur> cibles = new ArrayList<>();
	    for (Joueur j : partie.getJoueurs()) {
	        if (j.estVivant() && j.getId() != joueur.getId()) {
	            cibles.add(j);
	        }
	    }

	    String[] noms = new String[cibles.size()];
	    for (int i = 0; i < cibles.size(); i++) {
	        noms[i] = cibles.get(i).getNom();
	    }
	    String choixParDefaut = null;
	    if (noms.length > 0) {
	        choixParDefaut = noms[0];  // Si noms n'est pas vide, on choisit le premier élément
	    }

	    String choix = (String) JOptionPane.showInputDialog(
	        null,
	        joueur.getNom() + ", choisis une cible :",
	        "Vote",
	        JOptionPane.PLAIN_MESSAGE,
	        null,
	        noms,
	        choixParDefaut
	    );

	    if (choix == null) return null;

	    for (Joueur j : cibles) {
	        if (j.getNom().equals(choix)) {
	            return j;
	        }
	    }
	    return null;
	}
	private void jouerJour() {
		int temps = Integer.parseInt(tempsjour.getText());
	    JOptionPane.showMessageDialog(null, "Début de la discussion. Vous avez " + temps + " secondes.");

	    try {
	        Thread.sleep(temps * 1000); // Attente du temps défini
	    } catch (InterruptedException ex) {
	        ex.printStackTrace();
	    }

	    JOptionPane.showMessageDialog(null, "Fin du temps ! Place au vote.");
	    Map<Joueur, Integer> votes = new HashMap<>();

	    for (Joueur votant : partie.getJoueurs()) {
	        if (!votant.estVivant()) continue;

	        JOptionPane.showMessageDialog(null, votant.getNom() + ", c'est à toi de voter.");

	        Joueur cible = demanderCible(votant);
	        if (cible != null) {
	            votes.put(cible, votes.getOrDefault(cible, 0) + 1);
	        }
	    }

	    // Calcul du joueur le plus voté
	    Joueur elimine = null;
	    int maxVotes = 0;
	    List<Joueur> egalite = new ArrayList<>();

	    for (Map.Entry<Joueur, Integer> entry : votes.entrySet()) {
	        int nbVotes = entry.getValue();
	        if (nbVotes > maxVotes) {
	            maxVotes = nbVotes;
	            elimine = entry.getKey();
	            egalite.clear();
	            egalite.add(elimine);
	        } else if (nbVotes == maxVotes) {
	            egalite.add(entry.getKey());
	        }
	    }

	    if (egalite.size() > 1) {
	        // Égalité : tirage aléatoire parmi les égalisés
	        elimine = egalite.get(new Random().nextInt(egalite.size()));
	        JOptionPane.showMessageDialog(null, "Égalité ! La personne éliminée est choisie au hasard.");
	    }

	    if (elimine != null) {
	        elimine.tuer();
	        JOptionPane.showMessageDialog(null, elimine.getNom() + " a été éliminé !");
	        JOptionPane.showMessageDialog(null, "Son rôle était : " + elimine.getRole());
	    } else {
	        JOptionPane.showMessageDialog(null, "Personne n'a été éliminé.");
	    }
	}
}
