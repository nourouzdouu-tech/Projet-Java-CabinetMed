package ma.cabinetMed.repository.api.specificAPI;

import ma.cabinetMed.model.Dentiste;
import ma.cabinetMed.model.Secrétaire;
import ma.cabinetMed.model.Staff;
import ma.cabinetMed.model.Utilisateur;
import ma.cabinetMed.model.enums.ERole;
import ma.cabinetMed.repository.api.Exceptions.DaoException;

import java.util.List;

public interface IUtilisateurRepo {
    Utilisateur findByUsername(String username) throws DaoException;
    List<Utilisateur> findByRole(ERole role) throws DaoException;
    List<Staff> findAllStaff() throws DaoException;
    List<Dentiste> findAllDentistes() throws DaoException;
    List<Secrétaire> findAllSecretaires() throws DaoException;

    List<Utilisateur> findAll() throws DaoException;

    Utilisateur findById(Long identity) throws DaoException;

    Utilisateur save(Utilisateur newElement) throws DaoException;

    void update(Utilisateur newValuesElement) throws DaoException;

    void deleteBy(Long identity) throws DaoException;

    void delete(Utilisateur element) throws DaoException;
}
