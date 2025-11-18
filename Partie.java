import java.util.*;

public class Partie {
    private List<Joueur> joueurs = new ArrayList<>();
    private int nombreDeJoueurs;

    public Partie(int nombreDeJoueurs) {
        this.nombreDeJoueurs = nombreDeJoueurs;
        initialiserJoueurs();
    }

    private void initialiserJoueurs() {
        List<Role> rolesDistribues = genererRoles();

        for (int i = 0; i < nombreDeJoueurs; i++) {
            Joueur joueur = new Joueur(i + 1, "Joueur " + (i + 1), rolesDistribues.get(i));
            joueurs.add(joueur);
        }
    }

    private List<Role> genererRoles() {
        List<Role> roles = new ArrayList<>();
        int nbLoups = Math.max(1, nombreDeJoueurs / 4);
        int nbVoyante = 1;
        int nbVillageois = nombreDeJoueurs - nbLoups - nbVoyante;

        for (int i = 0; i < nbLoups; i++) 
        	roles.add(Role.LOUP_GAROU);
        	roles.add(Role.VOYANTE);
        for (int i = 0; i < nbVillageois; i++) 
        	roles.add(Role.VILLAGEOIS);
        	Collections.shuffle(roles);
        return roles;
    }

    public List<Joueur> getJoueurs() {
        return joueurs;
    }

        public Joueur getJoueurParId(int id) {
            for (Joueur j : joueurs) {
                if (j.getId() == id) {
                    return j; // Si on trouve le joueur, on le retourne
                }
            }
            return null; // Aucun joueur trouvé avec cet id
        }

        public boolean estFinie() 
        {
            int nbLoups = 0;
            int nbVillageois = 0;

            for (Joueur j : joueurs) 
            {
                if (j.estVivant()) 
                {
                    if (j.getRole() == Role.LOUP_GAROU) 
                    {
                        nbLoups++;
                    } else 
                    {
                        nbVillageois++;
                    }
                }
            }
            return nbLoups == 0 || nbLoups >= nbVillageois;
        }


        public String getVainqueur() {
            int nbLoups = 0;

            for (Joueur j : joueurs) {
                if (j.estVivant() && j.getRole() == Role.LOUP_GAROU) {
                    nbLoups++;
                }
            }

            if (nbLoups == 0) {
                return "Villageois";
            } else {
                return "Loups-Garous";
            }
        }

}
