import affichage.BulletinAfficheur;
import metier.*;
import utils.SaisieHelper;

/**
 * Classe principale — point d'entrée de l'application.
 * Contient uniquement la logique de coordination (aucune logique métier).
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("================================================");
        System.out.println("   GESTION DES NOTES — ISI SUPTECH L3RI       ");
        System.out.println("=================================================\n");

        // ------------------------------------------
        // ÉTAPE 1 : Saisir les informations de la classe
        // ------------------------------------------
        System.out.println("── ÉTAPE 1 : Informations de la classe ──────────────");
        String nomClasse = SaisieHelper.lireChaine("Nom de la classe (ex: L3 Informatique) : ");
        String niveau    = SaisieHelper.lireChaine("Niveau (ex: Licence 3)                 : ");

        Classe classe = new Classe(nomClasse, niveau);

        // Professeur principal (optionnel)
        System.out.print("Ajouter un professeur principal ? (o/n) : ");
        String choix = new java.util.Scanner(System.in).nextLine().trim().toLowerCase();
        if (choix.equals("o")) {
            String nomProf   = SaisieHelper.lireChaine("  Nom du professeur    : ");
            String prenomProf= SaisieHelper.lireChaine("  Prénom du professeur : ");
            String emailProf = SaisieHelper.lireChaine("  Email                : ");
            String telProf   = SaisieHelper.lireChaine("  Téléphone            : ");
            String grade     = SaisieHelper.lireChaine("  Grade (ex: Doctorat)  : ");
            String spec      = SaisieHelper.lireChaine("  Spécialité           : ");
            Professeur prof  = new Professeur(nomProf, prenomProf, emailProf, telProf, grade, spec);
            classe.setProfesseur(prof);
            System.out.println("  ✔ Professeur ajouté : " + prof);
        }

        // ------------------------------------------
        // ÉTAPE 2 : Saisir les matières et coefficients
        // ------------------------------------------
        System.out.println("\n── ÉTAPE 2 : Matières et coefficients ───────────────");
        int nbMatieres = SaisieHelper.lireEntier("Nombre de matières : ", 1, 20);

        for (int i = 0; i < nbMatieres; i++) {
            System.out.println("  Matière " + (i + 1) + " :");
            String nomMat = SaisieHelper.lireChaine("    Nom de la matière   : ");
            int    coef   = SaisieHelper.lireEntier("    Coefficient         : ", 1, 10);
            classe.ajouterMatiere(new Matiere(nomMat, coef));
            System.out.println("    ✔ Matière ajoutée : " + nomMat + " (Coef " + coef + ")");
        }

        // ------------------------------------------
        // ÉTAPE 3 : Saisir les étudiants
        // ------------------------------------------
        System.out.println("\n── ÉTAPE 3 : Étudiants ──────────────────────────────");
        int nbEtudiants = SaisieHelper.lireEntier("Nombre d'étudiants : ", 1, 200);

        for (int i = 0; i < nbEtudiants; i++) {
            System.out.println("  Étudiant " + (i + 1) + " :");
            String nom        = SaisieHelper.lireChaine("    Nom        : ");
            String prenom     = SaisieHelper.lireChaine("    Prénom     : ");
            String matricule  = SaisieHelper.lireChaine("    Matricule  : ");
            String email      = SaisieHelper.lireChaine("    Email      : ");
            String telephone  = SaisieHelper.lireChaine("    Téléphone  : ");

            Etudiant etudiant = new Etudiant(nom, prenom, matricule, email, telephone);

            // ------------------------------------------
            // ÉTAPE 4 : Saisir les notes par matière
            // ------------------------------------------
            System.out.println("    → Saisie des notes de " + prenom + " " + nom + " :");
            for (Matiere matiere : classe.getMatieres()) {
                System.out.println("      Matière : " + matiere.getNom());
                double devoir = SaisieHelper.lireDouble("        Note Devoir (0-20) : ", 0, 20);
                double examen = SaisieHelper.lireDouble("        Note Examen (0-20) : ", 0, 20);
                etudiant.ajouterNote(new Note(matiere, devoir, examen));
            }

            classe.ajouterEtudiant(etudiant);
            System.out.println("    ✔ Étudiant enregistré.");
        }

        // ------------------------------------------
        // ÉTAPE 5 & 6 : Calculer et classer
        // ------------------------------------------
        System.out.println("\n── Calcul des moyennes et classement en cours... ────");
        classe.classerEtudiants();
        System.out.println("  ✔ Classement effectué.\n");

        // ------------------------------------------
        // ÉTAPE 7 : Afficher les bulletins
        // ------------------------------------------
        BulletinAfficheur afficheur = new BulletinAfficheur();

        // Récapitulatif de la classe
        afficheur.afficherRecapitulatifClasse(classe);

        // Bulletin individuel de chaque étudiant
        for (Etudiant etudiant : classe.getEtudiants()) {
            afficheur.afficherBulletin(etudiant, classe);
        }

        SaisieHelper.fermer();
    }
}
