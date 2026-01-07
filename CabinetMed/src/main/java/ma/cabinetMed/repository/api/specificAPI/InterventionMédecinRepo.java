package ma.cabinetMed.repository.api.specificAPI;

import ma.cabinetMed.model.InterventionMédecin;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.repository.api.IDao;

import java.util.List;

public interface InterventionMédecinRepo extends IDao<InterventionMédecin, Long> {


    List<InterventionMédecin> findByConsultationId(Long consultationId) throws DaoException;


    void updateNoteMedecin(Long idIntervention, String noteMedecin) throws DaoException;


    void updateActe(Long idIntervention, String acte) throws DaoException;

    void updatePrixPatient(Long idIntervention, Double prixPatient) throws DaoException;


    void deleteByConsultationId(Long consultationId) throws DaoException;
}
