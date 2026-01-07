package ma.cabinetMed.presentation.controleur.consoleImpl;

import ma.cabinetMed.model.Consultation;
import ma.cabinetMed.model.Facture;
import ma.cabinetMed.model.InterventionMédecin;
import ma.cabinetMed.model.Ordonnance;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.service.api.specificAPI.ConsultationService;

import java.time.LocalDate;
import java.util.List;

public class ConsultationController {
    private final ConsultationService consultationService;

    // Constructor for dependency injection
    public ConsultationController(ConsultationService consultationService) {
        this.consultationService = consultationService;
    }

    // Find a consultation by ID
    public Consultation findById(Long idConsultation) {
        try {
            return consultationService.findById(idConsultation);
        } catch (DaoException e) {
            System.err.println("Erreur: " + e.getMessage());
            return null;
        }
    }

    // Find consultations by type
    public List<Consultation> findByTypeConsultation(String typeConsultation) {
        try {
            return consultationService.findByTypeConsultation(typeConsultation);
        } catch (DaoException e) {
            System.err.println("Erreur: " + e.getMessage());
            return null;
        }
    }

    // Find consultations by dossier medical ID
    public List<Consultation> findByDossierMedicalId(Long idDossierMedical) {
        try {
            return consultationService.findByDossierMedicalId(idDossierMedical);
        } catch (DaoException e) {
            System.err.println("Erreur: " + e.getMessage());
            return null;
        }
    }

    // Add ordonnance to a consultation
    public void addOrdonnance(Long idConsultation, Ordonnance ordonnance) {
        try {
            consultationService.addOrdonnance(idConsultation, ordonnance);
            System.out.println("Ordonnance ajoutée avec succès !");
        } catch (DaoException e) {
            System.err.println("Erreur: " + e.getMessage());
        }
    }

    // Add intervention to a consultation
    public void addIntervention(Long idConsultation, InterventionMédecin intervention) {
        try {
            consultationService.addIntervention(idConsultation, intervention);
            System.out.println("Intervention ajoutée avec succès !");
        } catch (DaoException e) {
            System.err.println("Erreur: " + e.getMessage());
        }
    }

    // Find all factures for a consultation
    public List<Facture> findAllFactures(Long idConsultation) {
        try {
            return consultationService.findAllFactures(idConsultation);
        } catch (DaoException e) {
            System.err.println("Erreur: " + e.getMessage());
            return null;
        }
    }

    // Update the date of a consultation
    public void updateDateConsultation(Long idConsultation, LocalDate dateConsultation) {
        try {
            consultationService.updateDateConsultation(idConsultation, dateConsultation);
            System.out.println("Date de consultation mise à jour avec succès !");
        } catch (DaoException e) {
            System.err.println("Erreur: " + e.getMessage());
        }
    }

    // Delete ordonnance from a consultation
    public void deleteOrdonnance(Long idConsultation) {
        try {
            consultationService.deleteOrdonnance(idConsultation);
            System.out.println("Ordonnance supprimée avec succès !");
        } catch (DaoException e) {
            System.err.println("Erreur: " + e.getMessage());
        }
    }

    // Delete intervention from a consultation
    public void deleteIntervention(Long idConsultation, Long idIntervention) {
        try {
            consultationService.deleteIntervention(idConsultation, idIntervention);
            System.out.println("Intervention supprimée avec succès !");
        } catch (DaoException e) {
            System.err.println("Erreur: " + e.getMessage());
        }
    }
}
