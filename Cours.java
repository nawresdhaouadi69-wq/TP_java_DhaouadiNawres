package ecole;
import java.util.ArrayList;
public class Cours {
    private String intitule;
    private Enseignant enseignantResponsable;
    private ArrayList<Etudiant> etudiants;
    public Cours(String intitule, Enseignant enseignantResponsable) {
        this.intitule = intitule;
        this.enseignantResponsable = enseignantResponsable;
        etudiants = new ArrayList<>();
    }
    public void ajouterEtudiant(Etudiant e) {
        etudiants.add(e); }
    public void afficherMeilleurEtudiant() {
        if (etudiants.isEmpty()) {
            System.out.println("Aucun etudiant inscrit.");
            return; }
        Etudiant meilleur = etudiants.get(0);
        for (int i = 1; i < etudiants.size(); i++) {
            if (etudiants.get(i).calculerMoyenne()
                    > meilleur.calculerMoyenne()) {

                meilleur = etudiants.get(i);
            }
        }
        System.out.println("Cours : " + intitule);
        System.out.println("Enseignant responsable : "
                + enseignantResponsable.getNom());
        System.out.println("Meilleur etudiant : "
                + meilleur.getNom());
        System.out.println("Moyenne : "
                + meilleur.calculerMoyenne());
    }
}