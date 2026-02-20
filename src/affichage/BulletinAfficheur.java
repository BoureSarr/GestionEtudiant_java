package affichage;

import metier.Classe;
import metier.Etudiant;
import metier.Note;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Classe dédiée à l'affichage des bulletins.
 * Sépare la logique d'affichage de la logique métier.
 */
public class BulletinAfficheur {

    private static final String SEPARATEUR_DOUBLE = "=".repeat(60);
    private static final String SEPARATEUR_SIMPLE = "-".repeat(60);

    /**
     * Affiche le bulletin complet d'un étudiant.
     */
    public void afficherBulletin(Etudiant etudiant, Classe classe) {
        System.out.println(SEPARATEUR_DOUBLE);
        System.out.printf("%30s%n", "BULLETIN");
        System.out.println(SEPARATEUR_DOUBLE);

        afficherInfosEtudiant(etudiant, classe);
        afficherResultatsMatieres(etudiant);
        afficherSynthese(etudiant, classe);

        System.out.println(SEPARATEUR_DOUBLE);
        System.out.println();
    }

    /**
     * Affiche les informations personnelles de l'étudiant.
     */
    private void afficherInfosEtudiant(Etudiant etudiant, Classe classe) {
        System.out.println("\nInformations étudiant");
        System.out.println("-".repeat(40));
        System.out.printf("%-12s: %s%n", "Nom", etudiant.getNom());
        System.out.printf("%-12s: %s%n", "Prénom", etudiant.getPrenom());
        System.out.printf("%-12s: %s%n", "Matricule", etudiant.getMatricule());
        System.out.printf("%-12s: %s%n", "Email", etudiant.getEmail());
        System.out.printf("%-12s: %s%n", "Téléphone", etudiant.getTelephone());
        System.out.printf("%-12s: %s%n", "Classe", classe.getNom());
    }

    /**
     * Affiche le tableau des résultats par matière.
     */
    private void afficherResultatsMatieres(Etudiant etudiant) {
        System.out.println("\nRésultats par matière");
        System.out.println(SEPARATEUR_SIMPLE);
        System.out.printf("%-20s %-10s %-10s %-10s %-5s%n",
                "Matière", "Devoir", "Examen", "Moyenne", "Coef");
        System.out.println(SEPARATEUR_SIMPLE);

        for (Note note : etudiant.getNotes()) {
            System.out.printf("%-20s %-10.2f %-10.2f %-10.2f %-5d%n",
                    note.getMatiere().getNom(),
                    note.getNoteDevoir(),
                    note.getNoteExamen(),
                    note.calculerMoyenne(),
                    note.getMatiere().getCoefficient());
        }
        System.out.println(SEPARATEUR_SIMPLE);
    }

    /**
     * Affiche la synthèse (moyenne générale, mention, rang).
     */
    private void afficherSynthese(Etudiant etudiant, Classe classe) {
        int totalCoef = etudiant.getNotes().stream()
                .mapToInt(n -> n.getMatiere().getCoefficient())
                .sum();

        String dateEdition = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        System.out.println("\nSynthèse");
        System.out.println("-".repeat(40));
        System.out.printf("%-22s: %d%n", "Total Coefficients", totalCoef);
        System.out.printf("%-22s: %.2f%n", "Moyenne Générale", etudiant.calculerMoyenneGenerale());
        System.out.printf("%-22s: %s%n", "Mention", etudiant.getMention());
        System.out.printf("%-22s: %d / %d%n", "Rang", etudiant.getRang(), classe.getNombreEtudiants());
        System.out.println();
        System.out.printf("Date d'édition : %s%n", dateEdition);
    }

    /**
     * Affiche le récapitulatif de tous les étudiants d'une classe.
     */
    public void afficherRecapitulatifClasse(Classe classe) {
        System.out.println(SEPARATEUR_DOUBLE);
        System.out.printf("  RÉCAPITULATIF DE LA CLASSE : %s%n", classe.getNom());
        System.out.println(SEPARATEUR_DOUBLE);
        System.out.printf("%-5s %-12s %-25s %-10s %-12s%n",
                "Rang", "Matricule", "Nom Complet", "Moyenne", "Mention");
        System.out.println(SEPARATEUR_SIMPLE);
        for (Etudiant e : classe.getEtudiants()) {
            System.out.printf("%-5d %-12s %-25s %-10.2f %-12s%n",
                    e.getRang(),
                    e.getMatricule(),
                    e.getNomComplet(),
                    e.calculerMoyenneGenerale(),
                    e.getMention());
        }
        System.out.println(SEPARATEUR_SIMPLE);
        System.out.printf("Moyenne de la classe : %.2f%n%n", classe.calculerMoyenneClasse());
    }
}
