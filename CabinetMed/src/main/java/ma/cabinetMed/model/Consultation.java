package ma.cabinetMed.model;

import ma.cabinetMed.model.enums.TypeConsultation;
import java.time.LocalDate;
import java.util.List;

public class Consultation {
    private Long idConsultation; // Identifiant unique de la consultation
    private TypeConsultation typeConsultation; // Type de consultation (par exemple, contrôle, urgence, etc.=//   private Ordonnance ordonnance; // Ordonnance associée à la consultation
    private DossierMedical dossierMedicale; // Dossier médical associé
    private List<Facture> factures; // Liste des factures associées
    private List<InterventionMédecin> interventions; // Liste des interventions médicales liées à cette consultation
    private LocalDate dateConsultation;
    private Ordonnance ordonnance;

    // Constructeur par défaut
    public Consultation() {
    }

    // Getters et setters
    public Long getIdConsultation() {
        return idConsultation;
    }

    public void setIdConsultation(Long idConsultation) {
        this.idConsultation = idConsultation;
    }

    public TypeConsultation getTypeConsultation() {
        return typeConsultation;
    }

    public void setTypeConsultation(TypeConsultation typeConsultation) {
        this.typeConsultation = typeConsultation;
    }

    public Ordonnance getOrdonnance() {
        return ordonnance;
    }

    public void setOrdonnance(Ordonnance ordonnance) {
        this.ordonnance = ordonnance;
    }

    public LocalDate getDateConsultation() {
        return dateConsultation;
    }

    public void setDateConsultation(LocalDate dateConsultation) {
        this.dateConsultation = dateConsultation;
    }

    public DossierMedical getDossierMedicale() {
        return dossierMedicale;
    }

    public void setDossierMedicale(DossierMedical dossierMedicale) {
        this.dossierMedicale = dossierMedicale;
    }

    public List<Facture> getFactures() {
        return factures;
    }

    public void setFactures(List<Facture> factures) {
        this.factures = factures;
    }

    public List<InterventionMédecin> getInterventions() {
        return interventions;
    }

    public void setInterventions(List<InterventionMédecin> interventions) {
        this.interventions = interventions;
    }


}

