package ma.cabinetMed.service.implementation;

import ma.cabinetMed.model.Dentiste;
import ma.cabinetMed.model.Secrétaire;
import ma.cabinetMed.model.Staff;
import ma.cabinetMed.model.Utilisateur;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.repository.api.specificAPI.IUtilisateurRepo;
import ma.cabinetMed.service.api.specificAPI.IUtilisateurService;

import java.util.List;

public class UtilisateurService implements IUtilisateurService {
    private final IUtilisateurRepo utilisateurRepo;

    public UtilisateurService(IUtilisateurRepo utilisateurRepo) {
        this.utilisateurRepo = utilisateurRepo;
    }

    @Override
    public Utilisateur findByUsername(String username) throws DaoException {
        return utilisateurRepo.findByUsername(username);
    }

    @Override
    public List<Staff> findAllStaff() throws DaoException {
        return utilisateurRepo.findAllStaff();
    }

    @Override
    public List<Dentiste> findAllDentistes() throws DaoException {
        return utilisateurRepo.findAllDentistes();
    }

    @Override
    public List<Secrétaire> findAllSecretaires() throws DaoException {
        return utilisateurRepo.findAllSecretaires();
    }

    @Override
    public List<Utilisateur> findAll() throws DaoException {
        return utilisateurRepo.findAll();
    }

    @Override
    public Utilisateur findById(Long idUtilisateur) throws DaoException {
        return utilisateurRepo.findById(idUtilisateur);
    }

}