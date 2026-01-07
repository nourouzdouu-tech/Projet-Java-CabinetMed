package ma.cabinetMed.service.api.specificAPI;
import ma.cabinetMed.model.Consultation;
import ma.cabinetMed.model.Facture;
import ma.cabinetMed.model.InterventionMédecin;
import ma.cabinetMed.model.Ordonnance;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import java.time.LocalDate;
import java.util.List;

public interface ConsultationService {

    Consultation findById(Long idConsultation) throws DaoException;


    List<Consultation> findByTypeConsultation(String typeConsultation) throws DaoException;

    List<Consultation> findByDossierMedicalId(Long idDossierMedical) throws DaoException;

    void addOrdonnance(Long idConsultation, Ordonnance ordonnance) throws DaoException;


    void addIntervention(Long idConsultation, InterventionMédecin intervention) throws DaoException;


    List<Facture> findAllFactures(Long idConsultation) throws DaoException;

    void updateDateConsultation(Long idConsultation, LocalDate dateConsultation) throws DaoException;

    void deleteOrdonnance(Long idConsultation) throws DaoException;


    void deleteIntervention(Long idConsultation, Long idIntervention) throws DaoException;
}
