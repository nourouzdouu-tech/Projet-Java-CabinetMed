package ma.cabinetMed.presentation.controleur.api;
import ma.cabinetMed.model.InterventionMédecin;
import ma.cabinetMed.service.api.specificAPI.InterventionMédecinService;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import java.util.List;

public interface InterventionMédecinController {


    List<InterventionMédecin> findByConsultationId(Long consultationId) throws DaoException;


    void updateNoteMedecin(Long idIntervention, String noteMedecin) throws DaoException;


    void updateActe(Long idIntervention, String acte) throws DaoException;


    void updatePrixPatient(Long idIntervention, Double prixPatient) throws DaoException;


    void deleteByConsultationId(Long consultationId) throws DaoException;
}

