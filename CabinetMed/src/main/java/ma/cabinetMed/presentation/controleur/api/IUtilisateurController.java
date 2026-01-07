package ma.cabinetMed.presentation.controleur.api;

import ma.cabinetMed.model.Utilisateur;
import ma.cabinetMed.repository.api.Exceptions.DaoException;

import java.util.List;

public interface IUtilisateurController {
    Utilisateur getUtilisateurByUsername(String username) throws DaoException;

    // Méthode pour récupérer tous les utilisateurs
    List<Utilisateur> getAllUtilisateurs() throws DaoException;

    // Méthode pour récupérer un utilisateur par son ID
    Utilisateur getUtilisateurById(Long idUtilisateur) throws DaoException;


}
