package ma.cabinetMed.utils;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class FileValidator {
    public static void validateUtilisateurFile(String filePath) {
        try {
            System.out.println("\n========== DÉBUT VALIDATION FICHIER ==========");
            File file = new File(filePath);

            // Check file existence and basic properties
            System.out.println("Chemin du fichier: " + file.getAbsolutePath());
            if (!file.exists()) {
                System.err.println("ERREUR: Le fichier n'existe pas!");
                return;
            }
            System.out.println("Taille du fichier: " + file.length() + " bytes");
            System.out.println("Permissions - Lecture: " + file.canRead() + ", Écriture: " + file.canWrite());

            // Read file content with explicit encoding
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {

                String header = reader.readLine();
                System.out.println("\nEN-TÊTE DU FICHIER:");
                System.out.println("'" + header + "'");
                if (header != null) {
                    System.out.println("Nombre de délimiteurs dans l'en-tête: " +
                            (header.length() - header.replace("-", "").length()));
                }

                System.out.println("\nCONTENU DU FICHIER:");
                String line;
                int lineNumber = 1;
                while ((line = reader.readLine()) != null) {
                    System.out.println("\nLigne " + lineNumber + ":");
                    System.out.println("Contenu brut: '" + line + "'");
                    String[] parts = line.split("-");
                    System.out.println("Nombre de champs: " + parts.length);
                    System.out.println("Détail des champs:");
                    for (int i = 0; i < parts.length; i++) {
                        System.out.println("  Champ " + i + ": '" + parts[i] + "'");
                    }
                    lineNumber++;
                }
            }
            System.out.println("\n========== FIN VALIDATION FICHIER ==========\n");

        } catch (IOException e) {
            System.err.println("ERREUR lors de la lecture du fichier:");
            e.printStackTrace();
        }
    }
}