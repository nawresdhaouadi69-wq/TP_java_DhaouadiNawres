package ecole;
public class Main {

    public static void main(String[] args) {
        Etudiant e1 = new Etudiant(
            "Ali", "Ben Salah", "ali@gmail.com", "E001");
        Etudiant e2 = new Etudiant(
            "Sara", "Ahmed", "sara@gmail.com", "E002");

        e1.ajouterNote(15);
        e1.ajouterNote(17);

        e2.ajouterNote(12);
        e2.ajouterNote(14);

        Enseignant ens1 = new Enseignant(
            "Mohamed", "Trabelsi", "mohamed@gmail.com",
            "Informatique", 20);
        Enseignant ens2 = new Enseignant(
            "Amira", "Khaled", "amira@gmail.com",
            "Mathematiques", 18);

        // Tableau polymorphique
        Personne[] personnes = {e1, e2, ens1, ens2};

        for (Personne p : personnes) {
            System.out.println("--------------------");
            p.afficherInfos();
        }
System.out.println("===== COURS =====");

Cours c = new Cours("Programmation Java", ens1);
c.ajouterEtudiant(e1);
c.ajouterEtudiant(e2);
c.afficherMeilleurEtudiant();

    }
}
