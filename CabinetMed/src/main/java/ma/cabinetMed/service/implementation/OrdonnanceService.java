package ma.cabinetMed.service.implementation;

import ma.cabinetMed.model.Ordonnance;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.repository.api.specificAPI.IOrdonnanceRepository;
import ma.cabinetMed.service.api.specificAPI.IOrdonnanceService;

import java.util.List;

public class OrdonnanceService implements IOrdonnanceService {
    private final IOrdonnanceRepository ordonnanceRepository;


    public OrdonnanceService(IOrdonnanceRepository ordonnanceRepository) {
        this.ordonnanceRepository = ordonnanceRepository;
    }

    @Override
    public Ordonnance findById(Long id) throws DaoException {
        try {
            return ordonnanceRepository.findById(id);
        } catch (Exception e) {
            throw new DaoException("Erreur lors de la recherche de l'ordonnance par ID", e);
        }
    }

    @Override
    public List<Ordonnance> findByPatientId(Long patientId) throws DaoException {
        try {
            return ordonnanceRepository.findByPatientId(patientId);
        } catch (Exception e) {
            throw new DaoException("Erreur lors de la recherche des ordonnances pour le patient ID: " + patientId, e);
        }
    }
    private IOrdonnanceService ordonnanceService;
    @Override
    public List<Ordonnance> findByDateEmission(String date) throws DaoException {
        try {
            return ordonnanceService.findByDateEmission(date);
        } catch (Exception e) {
            throw new DaoException("Erreur lors de la recherche des ordonnances par date d'émission : " + date, e);
        }
    }

    @Override
    public List<Ordonnance> findAll() throws DaoException {
        try {
            return ordonnanceRepository.findAll();
        } catch (Exception e) {
            throw new DaoException("Erreur lors de la récupération de toutes les ordonnances", e);
        }
    }

    @Override
    public Ordonnance save(Ordonnance ordonnance) throws DaoException {
        try {
            return ordonnanceRepository.save(ordonnance);
        } catch (Exception e) {
            throw new DaoException("Erreur lors de l'enregistrement de l'ordonnance", e);
        }
    }

    @Override
    public void update(Ordonnance ordonnance) throws DaoException {
        try {
            ordonnanceRepository.update(ordonnance);
        } catch (Exception e) {
            throw new DaoException("Erreur lors de la mise à jour de l'ordonnance", e);
        }
    }

    @Override
    public void deleteById(Long id) throws DaoException {
        try {
            ordonnanceRepository.deleteBy(id);
        } catch (Exception e) {
            throw new DaoException("Erreur lors de la suppression de l'ordonnance ID: " + id, e);
        }
    }

    @Override
    public void delete(Ordonnance ordonnance) throws DaoException {
        try {
            ordonnanceRepository.delete(ordonnance);
        } catch (Exception e) {
            throw new DaoException("Erreur lors de la suppression de l'ordonnance", e);
        }
    }
}
