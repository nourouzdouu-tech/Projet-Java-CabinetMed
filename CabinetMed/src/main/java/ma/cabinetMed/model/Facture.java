package ma.cabinetMed.model;

import ma.cabinetMed.model.enums.TypePaiement;
import java.time.LocalDate;

public class Facture {
    private long idFacture; // Identifiant unique de la facture
    private LocalDate dateFacturation; // Date de création de la facture
    private double montantTotal; // Montant total de la facture
    private double montantPaye; // Montant déjà payé
    private double montantRestant; // Montant restant à payer
    private Consultation consultation; // Consultation associée à cette facture
    private SituationFinancière situationFinanciere; // Situation financière liée à cette facture
    private TypePaiement typePaiement; // Type de paiement (Enum ou Classe)

    // Constructeur par défaut
    public Facture() {
    }

    // Méthode pour calculer le montant restant
    public void calculerMontantRestant() {
        this.montantRestant = this.montantTotal - this.montantPaye;
        if (this.montantRestant < 0) {
            this.montantRestant = 0; // On s'assure que le montant restant ne soit pas négatif
        }
    }

    // Getters et setters
    public long getIdFacture() {
        return idFacture;
    }

    public void setIdFacture(long idFacture) {
        this.idFacture = idFacture;
    }

    public LocalDate getDateFacturation() {
        return dateFacturation;
    }

    public void setDateFacturation(LocalDate dateFacturation) {
        this.dateFacturation = dateFacturation;
    }

    public double getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(double montantTotal) {
        this.montantTotal = montantTotal;
        calculerMontantRestant(); // Recalcul automatique du montant restant
    }

    public double getMontantPaye() {
        return montantPaye;
    }

    public void setMontantPaye(double montantPaye) {
        this.montantPaye = montantPaye;
        calculerMontantRestant(); // Recalcul automatique du montant restant
    }

    public double getMontantRestant() {
        return montantRestant;
    }

    public void setMontantRestant(double montantRestant) {
        this.montantRestant = montantRestant;
    }

    public Consultation getConsultation() {
        return consultation;
    }

    public void setConsultation(Consultation consultation) {
        this.consultation = consultation;
    }

    public SituationFinancière getSituationFinanciere() {
        return situationFinanciere;
    }

    public void setSituationFinanciere(SituationFinancière situationFinanciere) {
        this.situationFinanciere = situationFinanciere;
    }

    public TypePaiement getTypePaiement() {
        return typePaiement;
    }

    public void setTypePaiement(TypePaiement typePaiement) {
        this.typePaiement = typePaiement;
    }

}
