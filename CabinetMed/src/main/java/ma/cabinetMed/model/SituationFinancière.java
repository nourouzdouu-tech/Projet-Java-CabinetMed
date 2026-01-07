package ma.cabinetMed.model;
import java.time.LocalDate;
import java.util.List;

public class SituationFinancière {
    private Long idSituationFinanciere; // Identifiant unique de la situation financière
    private Patient patient; // Le dossier médical associé
    private List<Facture> factures; // Liste des factures associées
    private LocalDate dateCreation; // Date de création de la situation financière
    private Double montantGlobalRestant; // Montant total restant à payer
    private Double montantGlobalPaye; // Montant total payé

    // Constructeur par défaut
    public SituationFinancière() {
    }

    public Long getIdSituationFinanciere() {
        return idSituationFinanciere;
    }

    public void setIdSituationFinanciere(Long idSituationFinanciere) {
        this.idSituationFinanciere = idSituationFinanciere;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public List<Facture> getFactures() {
        return factures;
    }

    public void setFactures(List<Facture> factures) {
        this.factures = factures;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Double getMontantGlobalRestant() {
        return montantGlobalRestant;
    }

    public void setMontantGlobalRestant(Double montantGlobalRestant) {
        this.montantGlobalRestant = montantGlobalRestant;
    }

    public Double getMontantGlobalPaye() {
        return montantGlobalPaye;
    }

    public void setMontantGlobalPaye(Double montantGlobalPaye) {
        this.montantGlobalPaye = montantGlobalPaye;
    }

    public void orElseThrow(Object o) {

    }
    }




