package ma.cabinetMed.service.api.specificAPI;

import ma.cabinetMed.model.RendezVous;
import ma.cabinetMed.repository.api.Exceptions.DaoException;

import java.util.List;

public interface IRendezVousService {
    RendezVous findById(Long id) throws DaoException;

    List<RendezVous> findAll() throws DaoException;

    RendezVous save(RendezVous rendezVous) throws DaoException;

    void update(RendezVous rendezVous) throws DaoException;

    void deleteById(Long id) throws DaoException;

    void delete(RendezVous rendezVous) throws DaoException;

    List<RendezVous> findByPatientId(Long patientId) throws DaoException;
    List<RendezVous> findByDate(String date) throws DaoException;
}
