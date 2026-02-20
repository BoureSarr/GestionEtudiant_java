package metier;

/**
 * Représente la note d'un étudiant pour une matière donnée.
 * Contient une note devoir et une note examen.
 * Formule : moyenneMatiere = (examen * 2 + devoir) / 3
 */
public class Note {

    private Matiere matiere;
    private double noteDevoir;
    private double noteExamen;

    public Note(Matiere matiere, double noteDevoir, double noteExamen) {
        this.matiere = matiere;
        setNoteDevoir(noteDevoir);
        setNoteExamen(noteExamen);
    }

    public Matiere getMatiere() {
        return matiere;
    }

    public void setMatiere(Matiere matiere) {
        this.matiere = matiere;
    }

    public double getNoteDevoir() {
        return noteDevoir;
    }

    public void setNoteDevoir(double noteDevoir) {
        if (noteDevoir < 0 || noteDevoir > 20) {
            throw new IllegalArgumentException("La note devoir doit être entre 0 et 20. Valeur reçue : " + noteDevoir);
        }
        this.noteDevoir = noteDevoir;
    }

    public double getNoteExamen() {
        return noteExamen;
    }

    public void setNoteExamen(double noteExamen) {
        if (noteExamen < 0 || noteExamen > 20) {
            throw new IllegalArgumentException("La note examen doit être entre 0 et 20. Valeur reçue : " + noteExamen);
        }
        this.noteExamen = noteExamen;
    }

    /**
     * Calcule la moyenne de la matière : (examen * 2 + devoir) / 3
     */
    public double calculerMoyenne() {
        return (noteExamen * 2 + noteDevoir) / 3.0;
    }

    @Override
    public String toString() {
        return String.format("%-20s Devoir: %.2f  Examen: %.2f  Moyenne: %.2f  Coef: %d",
                matiere.getNom(), noteDevoir, noteExamen,
                calculerMoyenne(), matiere.getCoefficient());
    }
}
