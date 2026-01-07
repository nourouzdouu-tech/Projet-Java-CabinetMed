package ma.cabinetMed.repository.api.specificAPI;

import ma.cabinetMed.model.RendezVous;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.repository.api.IDao;

import java.util.List;

public interface IRendezVousRepository extends IDao<RendezVous, Long> {
    List<RendezVous> findByPatientId(Long patientId) throws DaoException;
    List<RendezVous> findByDate(String date) throws DaoException; // Format "yyyy-MM-dd"
}