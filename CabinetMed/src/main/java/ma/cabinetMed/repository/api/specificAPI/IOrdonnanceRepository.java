package ma.cabinetMed.repository.api.specificAPI;

import ma.cabinetMed.model.Ordonnance;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.repository.api.IDao;

import java.util.List;

    public interface IOrdonnanceRepository extends IDao<Ordonnance, Long> {

        List<Ordonnance> findByDateEmission(String date) throws DaoException;

        List<Ordonnance> findByPatientId(Long patientId) throws DaoException;
        List<Ordonnance> findByDate(String date) throws DaoException; // Format "yyyy-MM-dd"
    }

