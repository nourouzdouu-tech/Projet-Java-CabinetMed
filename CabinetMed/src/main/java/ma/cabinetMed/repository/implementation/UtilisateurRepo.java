package ma.cabinetMed.repository.implementation;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;

import ma.cabinetMed.model.Dentiste;
import ma.cabinetMed.model.Secrétaire;
import ma.cabinetMed.model.Staff;
import ma.cabinetMed.model.Utilisateur;
import ma.cabinetMed.model.enums.ERole;
import ma.cabinetMed.model.enums.Sexe;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.repository.api.specificAPI.IUtilisateurRepo;

public class UtilisateurRepo implements IUtilisateurRepo {
    private static final Path FILE_DB_PATH = Paths.get("myFileBase", "Utilisateur.txt");
    private static final String HEADER = "ID-NOM-PRENOM-USERNAME-PASSWORD-ROLES";
    private static final String DELIMITER = "-";


    static {
        try {
            Files.createDirectories(FILE_DB_PATH.getParent());
            if (!Files.exists(FILE_DB_PATH)) {
                Files.write(FILE_DB_PATH, Collections.singletonList(HEADER));
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to initialize database file", e);
        }
    }

    private String mapToLine(Utilisateur utilisateur) {
        String utilisateurStr = null;
        var id                = utilisateur.getId();
        var nom               = utilisateur.getNom();
        var prenom            = utilisateur.getPrenom();
        var nomUtilisateur    = utilisateur.getNomUtilisateur();
        var password          = utilisateur.getPassword();
        var role            = utilisateur.getRole();


        utilisateurStr = id + "-"
                + (nom == null ? "null" : nom) + "-"
                + (prenom == null ? "null" : prenom) + "-"
                + (nomUtilisateur == null ? "null" : nomUtilisateur) + "-"
                + (password == null ? "null" : password) + "-"
                + (role==null ? "null": role.toString());

        return utilisateurStr;
    }

    private Utilisateur mapToUtilisateur(String fileLine) throws DaoException {
        try {
            System.out.println("\n=== Début Mapping Ligne ===");
            System.out.println("Ligne à mapper: '" + fileLine + "'");

            String[] parts = fileLine.split("-");
            System.out.println("Nombre de parties trouvées: " + parts.length);

            if (parts.length != 6) {
                throw new DaoException("Format invalide: attendu 6 champs, trouvé " + parts.length);
            }

            // Create utilisateur first
            Utilisateur utilisateur = new Utilisateur();

            // Set each field with debug output
            try {
                utilisateur.setId(Long.parseLong(parts[0].trim()));
                System.out.println("ID set to: " + utilisateur.getId());
            } catch (NumberFormatException e) {
                System.err.println("Erreur parsing ID: " + parts[0]);
                throw e;
            }

            utilisateur.setNom(parts[1].trim());
            System.out.println("Nom set to: " + utilisateur.getNom());

            utilisateur.setPrenom(parts[2].trim());
            System.out.println("Prénom set to: " + utilisateur.getPrenom());

            utilisateur.setNomUtilisateur(parts[3].trim());
            System.out.println("Nom Utilisateur set to: " + utilisateur.getNomUtilisateur());

            utilisateur.setPassword(parts[4].trim());
            System.out.println("Password set");

            try {
                utilisateur.setRole(ERole.valueOf(parts[5].trim()));
                System.out.println("Rôle set to: " + utilisateur.getRole());
            } catch (IllegalArgumentException e) {
                System.err.println("Erreur parsing rôle: " + parts[5]);
                throw e;
            }

            System.out.println("=== Utilisateur créé avec succès ===");
            System.out.println(utilisateur.toString());
            System.out.println("=== Fin Mapping Ligne ===\n");

            return utilisateur;

        } catch (Exception e) {
            throw new DaoException("Erreur lors du mapping de la ligne: " + fileLine, e);
        }
    }


    @Override
    public Utilisateur findByUsername(String NomUtilisateur) throws DaoException {
        findAll().forEach(u -> System.out.println("Utilisateur chargé: " + u.getNomUtilisateur()));

        return findAll().stream()
                .filter(u -> u.getNomUtilisateur() != null && u.getNomUtilisateur().equalsIgnoreCase(NomUtilisateur))  // Vérification ajoutée
                .findFirst()
                .orElseThrow(() -> new DaoException("Utilisateur introuvable pour le username : " + NomUtilisateur));
    }


    @Override
    public List<Utilisateur> findByRole(ERole role) throws DaoException {
        return findAll().stream()
                .filter(u -> u.getRole().contains(role))
                .collect(Collectors.toList());
    }

    @Override
    public List<Staff> findAllStaff() throws DaoException {
        return findAll().stream()
                .filter(u -> u instanceof Staff)
                .map(u -> (Staff) u)
                .collect(Collectors.toList());
    }

    @Override
    public List<Dentiste> findAllDentistes() throws DaoException {
        return findAll().stream()
                .filter(u -> u instanceof Dentiste)
                .map(u -> (Dentiste) u)
                .collect(Collectors.toList());
    }

    @Override
    public List<Secrétaire> findAllSecretaires() throws DaoException {
        return findAll().stream()
                .filter(u -> u instanceof Secrétaire)
                .map(u -> (Secrétaire) u)
                .collect(Collectors.toList());
    }

    @Override
    public List<Utilisateur> findAll() throws DaoException {
        List<Utilisateur> utilisateurs = new ArrayList<>();
        try {
            Files.lines(FILE_DB_PATH)
                    .skip(1) // Ignore l'en-tête
                    .forEach(line -> {
                        try {
                            utilisateurs.add(mapToUtilisateur(line));
                        } catch (DaoException e) {
                            throw new RuntimeException("Erreur de mapping pour la ligne : " + line, e);
                        }
                    });
        } catch (IOException e) {
            throw new DaoException("Error reading users file", e);
        }
        return utilisateurs;
    }

    @Override
    public Utilisateur findById(Long identity) throws DaoException {

        return findAll().stream()
                .filter(u -> u.getId().equals(identity))
                .findFirst()
                .orElseThrow(() -> new DaoException("Utilisateur introuvable pour l'ID : " + identity));
    }

    @Override
    public Utilisateur save(Utilisateur newElement) throws DaoException {
        List<Utilisateur> utilisateurs = findAll();
        utilisateurs.add(newElement);
        saveAll(utilisateurs);
        return newElement;
    }

    @Override
    public void update(Utilisateur newValuesElement) throws DaoException {
        List<Utilisateur> utilisateurs = findAll();
        utilisateurs = utilisateurs.stream()
                .map(u -> u.getId().equals(newValuesElement.getId()) ? newValuesElement : u)
                .collect(Collectors.toList());
        saveAll(utilisateurs);
    }

    @Override
    public void deleteBy(Long identity) throws DaoException {
        List<Utilisateur> utilisateurs = findAll();
        utilisateurs.removeIf(u -> u.getId().equals(identity));
        saveAll(utilisateurs);
    }

    @Override
    public void delete(Utilisateur element) throws DaoException {
        deleteBy(element.getId());
    }

    private synchronized void saveAll(List<Utilisateur> utilisateurs) throws DaoException {
        try {
            List<String> lines = new ArrayList<>();
            lines.add(HEADER);
            lines.addAll(utilisateurs.stream()
                    .map(this::mapToLine)
                    .collect(Collectors.toList()));

            Files.write(FILE_DB_PATH, lines);
        } catch (IOException e) {
            throw new DaoException("Error saving users", e);
        }
    }
}
