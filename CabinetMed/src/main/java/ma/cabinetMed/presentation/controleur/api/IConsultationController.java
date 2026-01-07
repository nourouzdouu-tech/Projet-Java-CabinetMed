package ma.cabinetMed.presentation.controleur.api;
import ma.cabinetMed.model.Consultation;
import ma.cabinetMed.model.Facture;
import ma.cabinetMed.model.InterventionMédecin;
import ma.cabinetMed.model.Ordonnance;
import ma.cabinetMed.presentation.controleur.IEntityController;
import java.time.LocalDate;
import java.util.List;

public interface IConsultationController extends IEntityController<Consultation, Long> {


    List<Consultation> findByTypeConsultation(String typeConsultation);


    List<Consultation> findByDossierMedicalId(Long idDossierMedical);


    void addOrdonnance(Long idConsultation, Ordonnance ordonnance);


    void addIntervention(Long idConsultation, InterventionMédecin intervention);

    List<Facture> findAllFactures(Long idConsultation);

    void updateDateConsultation(Long idConsultation, LocalDate dateConsultation);


    void deleteOrdonnance(Long idConsultation);


    void deleteIntervention(Long idConsultation, Long idIntervention);
}
