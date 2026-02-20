package utils;

import java.util.Scanner;

/**
 * Classe utilitaire pour gérer la saisie utilisateur de façon robuste.
 */
public class SaisieHelper {

    private static final Scanner scanner = new Scanner(System.in);

    /**
     * Lit une chaîne de caractères non vide.
     */
    public static String lireChaine(String message) {
        String valeur;
        do {
            System.out.print(message);
            valeur = scanner.nextLine().trim();
            if (valeur.isEmpty()) {
                System.out.println("  ⚠ La saisie ne peut pas être vide. Réessayez.");
            }
        } while (valeur.isEmpty());
        return valeur;
    }

    /**
     * Lit un entier dans un intervalle [min, max].
     */
    public static int lireEntier(String message, int min, int max) {
        int valeur;
        while (true) {
            System.out.print(message);
            try {
                valeur = Integer.parseInt(scanner.nextLine().trim());
                if (valeur >= min && valeur <= max) return valeur;
                System.out.printf("  ⚠ Valeur invalide. Entrez un entier entre %d et %d.%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("  ⚠ Veuillez entrer un nombre entier valide.");
            }
        }
    }

    /**
     * Lit un double dans un intervalle [min, max].
     */
    public static double lireDouble(String message, double min, double max) {
        double valeur;
        while (true) {
            System.out.print(message);
            try {
                valeur = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
                if (valeur >= min && valeur <= max) return valeur;
                System.out.printf("  ⚠ Valeur invalide. Entrez un nombre entre %.1f et %.1f.%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("  ⚠ Veuillez entrer un nombre décimal valide.");
            }
        }
    }

    public static void fermer() {
        scanner.close();
    }
}
