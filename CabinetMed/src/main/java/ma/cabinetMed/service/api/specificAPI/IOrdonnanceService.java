package ma.cabinetMed.service.api.specificAPI;

import ma.cabinetMed.model.Ordonnance;
import ma.cabinetMed.repository.api.Exceptions.DaoException;

import java.util.List;

public interface IOrdonnanceService  {
    Ordonnance findById(Long id) throws DaoException;

    List<Ordonnance> findByPatientId(Long patientId) throws DaoException;
    List<Ordonnance> findByDateEmission(String date) throws DaoException;
    List<Ordonnance> findAll() throws DaoException;
    Ordonnance save(Ordonnance ordonnance) throws DaoException;
    void update(Ordonnance ordonnance) throws DaoException;
    void deleteById(Long id) throws DaoException;
    void delete(Ordonnance ordonnance) throws DaoException;
}