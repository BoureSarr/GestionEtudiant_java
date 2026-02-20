package metier;

/**
 * Représente un professeur, hérite de Personne.
 */
public class Professeur extends Personne {

    private String grade;
    private String specialite;

    public Professeur(String nom, String prenom, String email, String telephone,
                      String grade, String specialite) {
        super(nom, prenom, email, telephone);
        this.grade = grade;
        this.specialite = specialite;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    @Override
    public String toString() {
        return "Prof. " + getNomComplet() + " | Grade: " + grade + " | Spécialité: " + specialite;
    }
}
