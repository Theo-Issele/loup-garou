public class Joueur {
    private int id;
    private String nom;
    private Role role;
    private boolean estVivant;

    public Joueur(int id, String nom, Role role) {
        this.id = id;
        this.nom = nom;
        this.role = role;
        this.estVivant = true;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public Role getRole() { return role; }
    public boolean estVivant() { return estVivant; }
    public void tuer() { this.estVivant = false; }

   
    public String toString() {
        return nom + " (" + role + ")";
    }
}
