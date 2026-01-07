package ma.cabinetMed.presentation.controleur.consoleImpl;

import ma.cabinetMed.presentation.controleur.api.IUtilisateurController;
import ma.cabinetMed.repository.implementation.UtilisateurRepo;
import ma.cabinetMed.service.implementation.UtilisateurService;
import ma.cabinetMed.model.Utilisateur;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.utils.FileValidator;

import java.util.Collections;
import java.util.List;

public class UtilisateurController implements IUtilisateurController {

    private UtilisateurService service;
    private UtilisateurRepo utilisateurRepo;
    public UtilisateurController() {
        this.utilisateurRepo = new UtilisateurRepo();  // Initialisation de l'instance du repository
    }
    public void setService(UtilisateurService service) {
        this.service = service;
    }

    @Override
    public Utilisateur getUtilisateurByUsername(String username) throws DaoException {
    System.out.println("Utilisateur trouver "+" "+username);
        return service.findByUsername(username);
    }

    @Override
    public List<Utilisateur> getAllUtilisateurs() {
        // Example usage in your main method or test
        FileValidator.validateUtilisateurFile("myFileBase/Utilisateur.txt");
        try {
            List<Utilisateur> utilisateurs = service.findAll();
            System.out.println("=== Debug Information ===");
            System.out.println("Nombre d'utilisateurs trouvés : " + utilisateurs.size());

            utilisateurs.forEach(u -> {
                System.out.println("\nUtilisateur ID: " + u.getId());
                System.out.println("Nom: '" + u.getNom() + "'");
                System.out.println("Prénom: '" + u.getPrenom() + "'");
                System.out.println("Nom Utilisateur: '" + u.getNomUtilisateur() + "'");
                System.out.println("Rôle: '" + u.getRole() + "'");
                // Don't print password for security reasons
            });

            return utilisateurs;
        } catch (DaoException e) {
            System.err.println("=== Erreur Debug ===");
            System.err.println("Message: " + e.getMessage());
            System.err.println("Cause: " + (e.getCause() != null ? e.getCause().getMessage() : "Non spécifiée"));
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    @Override
    public Utilisateur getUtilisateurById(Long idUtilisateur) throws DaoException {
        try {
            System.out.println("Utilisateur trouver"+ " " + idUtilisateur);
            return utilisateurRepo.findById(idUtilisateur);  // Assurez-vous que 'utilisateurRepo' est correctement initialisé

        } catch (DaoException e) {
            System.err.println("Erreur lors de la récupération de l'utilisateur avec l'ID : " + idUtilisateur);
            throw e;  // Re-throw l'exception pour la propagation dans la couche supérieure
        }
    }




}
