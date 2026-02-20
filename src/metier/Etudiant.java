package metier;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente un étudiant, hérite de Personne.
 * Possède une liste de notes et un rang dans sa classe.
 */
public class Etudiant extends Personne {

    private String matricule;
    private List<Note> notes;
    private int rang;

    public Etudiant(String nom, String prenom, String matricule, String email, String telephone) {
        super(nom, prenom, email, telephone);
        this.matricule = matricule;
        this.notes = new ArrayList<>();
        this.rang = 0;
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public List<Note> getNotes() {
        return notes;
    }

    public int getRang() {
        return rang;
    }

    public void setRang(int rang) {
        this.rang = rang;
    }

    /**
     * Ajoute une note à la liste des notes de l'étudiant.
     */
    public void ajouterNote(Note note) {
        this.notes.add(note);
    }

    /**
     * Calcule la moyenne générale pondérée de l'étudiant.
     * Formule : somme(moyenneMatiere * coef) / sommeCoef
     */
    public double calculerMoyenneGenerale() {
        double somme = 0;
        int sommeCoef = 0;
        for (Note note : notes) {
            somme += note.calculerMoyenne() * note.getMatiere().getCoefficient();
            sommeCoef += note.getMatiere().getCoefficient();
        }
        if (sommeCoef == 0) return 0;
        return somme / sommeCoef;
    }

    /**
     * Retourne la mention correspondant à la moyenne générale.
     */
    public String getMention() {
        double moyenne = calculerMoyenneGenerale();
        if (moyenne >= 16) return "Très Bien";
        if (moyenne >= 14) return "Bien";
        if (moyenne >= 12) return "Assez Bien";
        if (moyenne >= 10) return "Passable";
        return "Ajourné";
    }

    @Override
    public String toString() {
        return String.format("%-10s | %-20s | Moy: %.2f | Mention: %-10s | Rang: %d",
                matricule, getNomComplet(), calculerMoyenneGenerale(), getMention(), rang);
    }
}
