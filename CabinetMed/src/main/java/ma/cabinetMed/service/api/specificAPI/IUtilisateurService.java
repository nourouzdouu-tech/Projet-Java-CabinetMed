package ma.cabinetMed.service.api.specificAPI;

import ma.cabinetMed.model.Dentiste;
import ma.cabinetMed.model.Secrétaire;
import ma.cabinetMed.model.Staff;
import ma.cabinetMed.model.Utilisateur;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.repository.api.Exceptions.UtilisateurException;

import java.util.List;

public interface IUtilisateurService {
    Utilisateur findById(Long idUtilisateur) throws UtilisateurException;
    List<Utilisateur> findAll() throws UtilisateurException;
    Utilisateur findByUsername(String username) throws UtilisateurException;
    List<Staff> findAllStaff() throws DaoException;
    List<Dentiste> findAllDentistes() throws DaoException;
    List<Secrétaire> findAllSecretaires() throws DaoException;
}
