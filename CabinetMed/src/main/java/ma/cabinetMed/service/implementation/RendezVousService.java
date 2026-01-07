package ma.cabinetMed.service.implementation;

import ma.cabinetMed.model.RendezVous;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.repository.api.specificAPI.IRendezVousRepository;
import ma.cabinetMed.service.api.specificAPI.IRendezVousService;

import java.util.List;

public class RendezVousService implements IRendezVousService {
    private final IRendezVousRepository rendezVousRepository;

    public RendezVousService(IRendezVousRepository repository) {
        this.rendezVousRepository = repository;
    }

    @Override
    public RendezVous findById(Long id) throws DaoException {
        try {
            return rendezVousRepository.findById(id);
        } catch (Exception e) {
            throw new DaoException ("Error fetching RendezVous by ID", e);
        }
    }

    @Override
    public List<RendezVous> findAll() throws DaoException  {
        try {
            return rendezVousRepository.findAll();
        } catch (Exception e) {
            throw new DaoException ("Error fetching all RendezVous", e);
        }
    }

    @Override
    public RendezVous save(RendezVous rendezVous) throws DaoException  {
        try {
            return rendezVousRepository.save(rendezVous);
        } catch (Exception e) {
            throw new DaoException ("Error saving RendezVous", e);
        }
    }

    @Override
    public void update(RendezVous rendezVous) throws DaoException {
        try {
            rendezVousRepository.update(rendezVous);
        } catch (Exception e) {
            throw new DaoException ("Error updating RendezVous", e);
        }
    }

    @Override
    public void deleteById(Long id) throws DaoException  {
        try {
            rendezVousRepository.deleteBy(id);
        } catch (Exception e) {
            throw new DaoException ("Error deleting RendezVous by ID", e);
        }
    }

    @Override
    public void delete(RendezVous rendezVous) throws DaoException  {
        try {
            rendezVousRepository.delete(rendezVous);
        } catch (Exception e) {
            throw new DaoException ("Error deleting RendezVous", e);
        }
    }

    @Override
    public List<RendezVous> findByPatientId(Long patientId) throws DaoException  {
        try {
            return rendezVousRepository.findByPatientId(patientId);
        } catch (Exception e) {
            throw new DaoException ("Error fetching RendezVous by Patient ID", e);
        }
    }

    @Override
    public List<RendezVous> findByDate(String date) throws DaoException  {
        try {
            return rendezVousRepository.findByDate(date);
        } catch (Exception e) {
            throw new DaoException ("Error fetching RendezVous by Date", e);
        }
    }
}