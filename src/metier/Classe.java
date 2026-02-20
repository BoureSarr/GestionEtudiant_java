package metier;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Représente une classe scolaire.
 * Contient des étudiants, des matières et un professeur principal.
 */
public class Classe {

    private String nom;
    private String niveau;
    private Professeur professeur;
    private List<Etudiant> etudiants;
    private List<Matiere> matieres;

    public Classe(String nom, String niveau) {
        this.nom = nom;
        this.niveau = niveau;
        this.etudiants = new ArrayList<>();
        this.matieres = new ArrayList<>();
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getNiveau() {
        return niveau;
    }

    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }

    public Professeur getProfesseur() {
        return professeur;
    }

    public void setProfesseur(Professeur professeur) {
        this.professeur = professeur;
    }

    public List<Etudiant> getEtudiants() {
        return etudiants;
    }

    public List<Matiere> getMatieres() {
        return matieres;
    }

    /**
     * Ajoute un étudiant à la classe.
     */
    public void ajouterEtudiant(Etudiant etudiant) {
        this.etudiants.add(etudiant);
    }

    /**
     * Ajoute une matière à la classe.
     */
    public void ajouterMatiere(Matiere matiere) {
        this.matieres.add(matiere);
    }

    /**
     * Retourne le nombre d'étudiants dans la classe.
     */
    public int getNombreEtudiants() {
        return etudiants.size();
    }

    /**
     * Trie les étudiants par moyenne générale décroissante
     * et attribue les rangs (gestion des égalités).
     */
    public void classerEtudiants() {
        etudiants.sort(Comparator.comparingDouble(Etudiant::calculerMoyenneGenerale).reversed());

        int rang = 1;
        for (int i = 0; i < etudiants.size(); i++) {
            if (i > 0) {
                double moyenneActuelle = etudiants.get(i).calculerMoyenneGenerale();
                double moyennePrecedente = etudiants.get(i - 1).calculerMoyenneGenerale();
                if (moyenneActuelle < moyennePrecedente) {
                    rang = i + 1;
                }
                // Égalité : même rang que le précédent
            }
            etudiants.get(i).setRang(rang);
        }
    }

    /**
     * Calcule la moyenne générale de la classe.
     */
    public double calculerMoyenneClasse() {
        if (etudiants.isEmpty()) return 0;
        double somme = 0;
        for (Etudiant e : etudiants) {
            somme += e.calculerMoyenneGenerale();
        }
        return somme / etudiants.size();
    }

    @Override
    public String toString() {
        return "Classe: " + nom + " | Niveau: " + niveau + " | Effectif: " + etudiants.size();
    }
}
